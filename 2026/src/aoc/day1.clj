(ns aoc.day1
  (:require [clojure.java.io :as io]))

(defn read-input-to-vec [path]
  (with-open [r (io/reader path)]
    (mapv parse-long (line-seq r))))

(defn most-frequent [xs]
  (map key (sort-by val > xs)))

(defn least-frequent [xs]
  (map key (sort-by val < xs)))

(defn solve [path cmp]
  (->> path
       read-input-to-vec
       frequencies
       (sort-by val cmp)
       (map key)
       (take 3) ;
       (reduce *)))

(defn solve-part1 [path]
  (solve path >))

(defn solve-part2 [path]
  (solve path <))
