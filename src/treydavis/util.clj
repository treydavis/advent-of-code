(ns treydavis.util
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn input
  "Slurps resources/<year>/day<NN>-input as a string."
  [year day]
  (slurp (io/resource (format "%d/day%02d-input" year day))))

(defn lines
  "Like `input`, but split into lines."
  [year day]
  (str/split-lines (input year day)))
