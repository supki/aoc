(ns aoc.day5
  (:require [clojure.string :as str]))

(def matchers
  [[#"\[([0-9]+)\]" (fn [[_ n]] {:tag :append :value (parse-long n)})]
   [#"\[\*([0-9]+)\]"  (fn [[_ n]] {:tag :multiply :value (parse-long n)})]
   [#"\[/([0-9]+)\]"  (fn [[_ n]] {:tag :divide :value (parse-long n)})]
   [#"\[([0-9]+)->([0-9]+)\]"  (fn [[_ n m]] {:tag :translate :from n :to m})]
   [#"\[oct\]"  (fn [[_ n m]] {:tag :oct})]
   [#"\[bksp\]"  (fn [[_ n m]] {:tag :bksp})]])

(defn parse-command [s]
  (some (fn [[pattern handler]] (some-> (re-matches pattern s) handler))
        matchers))

(defn read-input [path]
  (mapv parse-command (str/split (slurp path) #"\s")))

(defn apply-command [cmd n]
  (case (:tag cmd)
    :append (+ (* n 10) (:value cmd))
    :multiply (* n (:value cmd))
    :divide (quot n (:value cmd))
    :translate (parse-long (str/replace n (:from cmd) (:to cmd)))
    :oct (parse-long (Long/toOctalString n))
    :bksp (quot n 10)))

(defn press-button [cmds n]
  (map #(apply-command % n) cmds))

(defn pressing-buttons-with-fuel [cmds x fuel]
  (loop [seen #{x}
         xs [[x fuel]]]
    (if (empty? xs)
      seen
      (let [[x fuel] (first xs)]
        (if (zero? fuel)
          (recur (into seen [x]) (vec (rest xs)))
          (let [ys0 (press-button cmds x)
                seen+ (into seen [x])
                ys1 (filter (complement seen+) ys0)]
            (recur seen+ (into (vec (rest xs)) (map (fn [y] [y (dec fuel)]) ys1)))))))))

(defn pressing-buttons-layered [cmds x]
  (loop [seen #{x}
         xs #{x}]
    (if (empty? xs)
      seen
      (let [ys (into #{} (comp (mapcat #(press-button cmds %)) (filter #(<= % 9999)) (remove seen)) xs)]
        (recur (into seen ys) ys)))))

(defn solve-part1 [path]
  (reduce + (pressing-buttons-with-fuel (read-input path) 0 3)))

(defn solve-part2 [path]
  (reduce + (pressing-buttons-layered (read-input path) 0)))
