(ns treydavis.advent-of-code-2026.day06
  (:require [clojure.string :as str]
            [treydavis.util :as util]))

(defn parse-line [line]
  (let [[n rest] (str/split (str/trim line) #"-")]
    [n (str/split rest #",")]))

(def day06-input (into {} (map parse-line (util/lines 2026 6))))

(defn connections [graph ids]
  (set (mapcat graph ids)))
