(ns aoc.day4
  (:require [clojure.java.io :as io]))

(defn read-input-to-vec [path]
  (with-open [r (io/reader path)]
    (vec (line-seq r))))

(defn split-line [n pad s]
  (partition n n (replicate n pad) s))

(defn can-merge-line? [s]
  (<= (count (disj (set s) \?)) 1))

(defn transpose [ss]
  (apply map list ss))

(defn can-merge-instructions? [ss]
  (every? can-merge-line? (transpose ss)))

(defn solve [s]
  (some #(when (can-merge-instructions? (split-line % \? s)) %) (range 1 (inc (count s)))))

(defn solve-part1 [path]
  (->> path
       read-input-to-vec
       (map solve)
       (reduce +)))

(defn solve-part2 [path]
  (->> path
       read-input-to-vec
       (apply str)
       solve))
