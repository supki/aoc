(ns aoc.day3-test
  (:require [clojure.test :refer :all]
            [clojure.string :as str]
            [aoc.day3 :as day3]
            [aoc.test_helper :as helper]))

(deftest part1-example
  (is (= 1 (day3/solve-part1 "./input/day3.example1")))
  (is (= 1 (day3/solve-part1 "./input/day3.example2")))
  (is (= 1 (day3/solve-part1 "./input/day3.example3")))
  (is (= 1 (day3/solve-part1 "./input/day3.example4")))
  (is (= 2 (day3/solve-part1 "./input/day3.example5")))
  (is (= 2 (day3/solve-part1 "./input/day3.example6")))
  (is (= 2 (day3/solve-part1 "./input/day3.example7")))
  (is (= 2 (day3/solve-part1 "./input/day3.example8")))
  (is (= 5 (day3/solve-part1 "./input/day3.example9")))
  (is (= 30 (day3/solve-part1 "./input/day3.example10"))))

(deftest part1-problem
  (helper/is-golden "./output/day3.part1" (day3/solve-part1 "./input/day3.problem")))

(deftest part2-example
  (is (= 1 (day3/solve-part2 "./input/day3.example11")))
  (is (= 1 (day3/solve-part2 "./input/day3.example12")))
  (is (= 1 (day3/solve-part2 "./input/day3.example13")))
  (is (= 1 (day3/solve-part2 "./input/day3.example14")))
  (is (= 6 (day3/solve-part2 "./input/day3.example15")))
  (is (= 6 (day3/solve-part2 "./input/day3.example16")))
  (is (= 5 (day3/solve-part2 "./input/day3.example17")))
  (is (= 196 (day3/solve-part2 "./input/day3.example18"))))

(deftest part2-problem
  (helper/is-golden "./output/day3.part2" (day3/solve-part2 "./input/day3.problem")))
