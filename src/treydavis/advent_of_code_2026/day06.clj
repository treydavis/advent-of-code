(ns treydavis.advent-of-code-2026.day06
  (:require [clojure.set :as set]
            [clojure.string :as str]
            [treydavis.util :as util]))

(defn parse-line [line]
  (let [[n rest] (str/split (str/trim line) #"-")]
    [n (str/split rest #",")]))

(defn bidirectional-pairs [[a bs]]
  (mapcat (fn [b] [[a b] [b a]]) bs))

(def day06-input
  (->> (util/lines 2026 6)
       (map parse-line)
       (mapcat bidirectional-pairs)
       (group-by first)
       (#(update-vals % (partial mapv second)))))

(defn connections [graph ids]
  (set (mapcat graph ids)))

(defn next-connections [graph ids excluded]
  (set/difference (connections graph ids) excluded))

(def two-or-three-connection-ids
  (->> day06-input
       (filter (fn [[_ v]] (#{2 3} (count v))))
       (map first)
       set))

(defn part-1-solution [graph start-ids]
  (let [all-ids (set (keys graph))
        total (count all-ids)]
    (loop [ids start-ids]
      (if (= (count ids) (dec total))
        (first (set/difference all-ids ids))
        (recur (connections graph ids))))))
