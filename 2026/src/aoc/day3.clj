(ns aoc.day3
  (:require [clojure.string :as str]
            [clojure.set :as set]))

(defn parse-map [s]
  (into []
        (for [[x line] (map-indexed vector (str/split-lines s))
              [y char] (map-indexed vector line)
              :when (= char \#)]
          [x y])))

(defn parse-input [path]
  (let [m (parse-map (slurp path))]
     (into #{} m)))

(defn p-> [[x0 y0] [x1 y1]]
  (or (> x0 x1) (> y0 y1)))

(defn squares-at [trees p0 r?]
  (let [[x0 y0] p0
        p1s (filter #(p-> % p0) trees)]
    (into #{}
      (keep
        (fn [p1]
          (let [[x1 y1] p1
                dx (- x1 x0)
                dy (- y1 y0)
                p2 [(+ x1 dy) (- y1 dx)]
                [x2 y2] p2
                p3 [(- x2 dx) (- y2 dy)]]
            (when (and (or r? (= dx 0))
                       (trees p2)
                       (trees p3))
                 #{p0 p1 p2 p3})))
          p1s))))

(defn count-squares [trees r?]
  (count (reduce (fn [acc p] (set/union acc (squares-at trees p r?))) #{} trees)))

(defn solve-part1 [path]
  (count-squares (parse-input path) false))

(defn solve-part2 [path]
  (count-squares (parse-input path) true))
