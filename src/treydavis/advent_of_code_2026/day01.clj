(ns treydavis.advent-of-code-2026.day01
  (:require [treydavis.util :as util]))

;; --- Day 1: ---

;; Paste puzzle description here.

(def day01-input (map parse-long (util/lines 2026 1)))

(->> day01-input
     frequencies
     (sort-by val >)
     (take 3)
     (map key)
     (reduce *))

(->> day01-input
     frequencies
     (sort-by val)
     (take 3)
     (map key)
     (reduce *))
