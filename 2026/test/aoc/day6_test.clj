(ns aoc.day6-test
  (:require [clojure.test :refer :all]
            [clojure.string :as str]
            [aoc.day6 :as day6]
            [aoc.test_helper :as helper]))

(deftest part1-example
  (is (= "6" (day6/solve-part1 "./input/day6.example"))))

(deftest part1-problem
  (helper/is-golden "./output/day6.part1" (day6/solve-part1 "./input/day6.problem")))

(deftest part1-example
  (is (= [12 22] (day6/solve-part2 "./input/day6.example"
                                   {:id "1" :coords [11 20]}
                                   {:id "2" :coords [10 22]}
                                   {:id "3" :coords [12 20]}
                                   "7"))))

(deftest part2-problem
  (helper/is-golden "./output/day6.part2"
                    (day6/solve-part2 "./input/day6.problem"
                                      {:id "1" :coords [47 30]}
                                      {:id "2" :coords [29 59]}
                                      {:id "3" :coords [56 35]}
                                      "2026")))
