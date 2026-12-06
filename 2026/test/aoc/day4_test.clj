(ns aoc.day4-test
  (:require [clojure.test :refer :all]
            [clojure.string :as str]
            [aoc.day4 :as day4]
            [aoc.test_helper :as helper]))

(deftest part1-example
  (is (= 3 (day4/solve "rgbrgbrgbr")))
  (is (= 2 (day4/solve "?rv")))
  (is (= 5 (day4/solve "vo??v???y")))
  (is (= 4 (day4/solve "??bg?v??")))
  (is (= 1 (day4/solve "??b?????")))
  (is (= 1 (day4/solve "???"))))

(deftest part1-problem
  (helper/is-golden "./output/day4.part1" (day4/solve-part1 "./input/day4.problem")))

(deftest part2-example
  (is (= 16 (day4/solve "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r"))))

(deftest part2-problem
  (helper/is-golden "./output/day4.part2" (day4/solve-part2 "./input/day4.problem")))
