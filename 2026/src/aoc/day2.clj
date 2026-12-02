(ns aoc.day2
  (:require [clojure.string :as str]))

(def color->number
  {\r 1
   \o 2
   \y 3
   \g 4
   \b 5
   \v 6})

(defn read-input [path]
  (str/trim-newline (slurp path)))

(defn move [x y]
  (if (< x y)
      (- y x)
      (- 6 (- x y))))

(defn pairs [xs]
  (partition 2 1 xs))

(def starting-position \r)

(defn solve [s]
  (->> s
       (cons starting-position)
       (map color->number)
       pairs
       (map #(apply move %))
       (reduce +)))

(defn solve-part1 [path]
  (solve (read-input path)))

(def as-far-as-possible-order
  {\r 0
   \v 1
   \b 2
   \g 3
   \y 4
   \o 5})

(defn solve2 [s]
  (solve (sort-by as-far-as-possible-order s)))

(defn solve-part2 [path]
  (solve2 (read-input path)))
