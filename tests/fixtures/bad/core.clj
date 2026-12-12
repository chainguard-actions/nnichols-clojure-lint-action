(ns bad.core)

(defn broken
  []
  (totally-undefined-fn 1 2))
