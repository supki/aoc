(ns aoc.day2-test
  (:require [clojure.test :refer :all]
            [clojure.string :as str]
            [aoc.day2 :as day2]
            [aoc.test_helper :as helper]))

(deftest part1-example
  (is (= 16 (day2/solve "obbvb")))
  (is (= 11 (day2/solve "roygbv")))
  (is (= 30 (day2/solve "vbgyor")))
  (is (= 35 (day2/solve "vvvvvv"))))

(deftest part1-problem
  (helper/is-golden "./output/day2.part1" (day2/solve-part1 "./input/day2.problem")))

(deftest part2-example
  (is (= 32 (day2/solve2 "rybryb")))
  (is (= 33 (day2/solve2 "vrvbvg")))
  (is (= 55 (day2/solve2 "groovyyoyo")))
  (is (= 103 (day2/solve2 "roygbvroygbvroygbv"))))

(deftest part2-problem
  (helper/is-golden "./output/day2.part2" (day2/solve-part2 "./input/day2.problem")))
