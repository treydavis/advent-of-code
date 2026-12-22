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

(defn next-connections [graph ids]
  (set/difference (connections graph ids) ids))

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

(defn corner? [graph id]
  (= 2 (count (graph id))))

(defn follow-edge [graph border corner first-step]
  (loop [current first-step
         visited [corner first-step]]
    (if (corner? graph current)
      (set visited)
      (let [[next-id] (->> (graph current)
                           (filter border)
                           (remove (set visited)))]
        (recur next-id (conj visited next-id))))))

(def corner
  (->> two-or-three-connection-ids
       (filter #(corner? day06-input %))
       sort
       first))

(def column
  (follow-edge day06-input two-or-three-connection-ids
               corner (second (day06-input corner))))

(def row
  (follow-edge day06-input two-or-three-connection-ids
               corner (first (day06-input corner))))

(defn layers [graph start]
  (loop [result [start]
         accumulated start]
    (let [next-ids (set/difference (next-connections graph (peek result))
                                   accumulated)]
      (if (empty? next-ids)
        result
        (recur (conj result next-ids)
               (set/union accumulated next-ids))))))

(def row-layers (layers day06-input row))

(def column-layers (layers day06-input column))
