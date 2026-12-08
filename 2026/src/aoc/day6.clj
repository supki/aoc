(ns aoc.day6
  (:require [clojure.string :as str]
            [clojure.set :as set]))

(defn parse-instruction-manual-line [s]
  (let [xs (str/split s #",|-")]
    {:id (first xs)
     :connected-to (set (rest xs))}))

(defn parse-instruction-manual [s]
  (map parse-instruction-manual-line (str/split-lines s)))

(defn read-input [path]
  (parse-instruction-manual (slurp path)))

(defn add-connections-at [manual id xs]
  (update manual
          id
          (fn [ys] (if (nil? ys) xs (into ys xs)))))

(defn add-connections [manual {:keys [id connected-to] :as _}]
  (reduce (fn [acc id2] (add-connections-at acc id2 #{id}))
          (add-connections-at manual id connected-to)
          connected-to))

(defn all-connections [manual]
  (reduce add-connections {} manual))

(defn extract-corner [g]
  (let [p (first (keep #(when (= (count (val %)) 2) (key %)) g))]
    [p (dissoc g p)]))

(defn corner-neighbor? [g p]
  (= 2 (count (get g p))))

(defn border-neighbor? [g p]
  (>= 3 (count (get g p))))

(defn make-top-row-iter [g acc0 p g0]
  (let [neighbor (first (filter #(border-neighbor? g %) (set/intersection (get g p) (set (keys g0)))))
        g1 (dissoc g0 neighbor)
        acc1 (conj acc0 neighbor)]
    (if (corner-neighbor? g neighbor)
      [acc1 g1]
      (make-top-row-iter g acc1 neighbor g1))))

(defn make-top-row [g0]
  (let [[p g1] (extract-corner g0)]
    (make-top-row-iter g0 [p] p g1)))

(defn make-other-rows-iter [g acc xs g0]
  (if (empty? g0)
    acc
    (let [ys (mapv #(key (first (select-keys g0 (get g %)))) xs)
          g1 (apply dissoc g0 ys)]
      (make-other-rows-iter g (conj acc ys) ys g1))))

(defn make-other-rows [g xs g0]
  (make-other-rows-iter g [] xs g0))

; first, we extract a random corner in `extract-corner'
; then, we connect the extracted corner to another neighboring corner,
; thus establishing a "top" row
; then, we go "down" from the "top" row, creating other rows one-by-one
; until all nodes are visited
; at every point we carefully remove visited nodes from the pool of
; available nodes to ensure the only available neighbors are the ones
; we want, in particular, the only available neighbor in `make-top-row-iter` is
; the next node in the "top" row, and the only available neighbor in `make-other-rows-iter'
; is the node directly "under" the node we are looking at.
(defn make-grid [g]
  (let [[top-row g0] (make-top-row g)
        other-rows (make-other-rows g top-row g0)]
    (into [top-row] other-rows)))

(defn middle [xs]
  (nth xs (/ (count xs) 2)))

(defn solve-part1 [path]
  (->> path
       read-input
       all-connections
       make-grid
       middle
       middle))
