(ns tic-tac-toe.main
  (:require [reagent.dom :as rdom]
            [c3kit.wire.js :as wjs]
            [tic-tac-toe.app :refer [app]]))

(defn ^:export main []
  (rdom/render [app] (wjs/element-by-id "app")))

(defn ^:export mount
  "Starts the game inside `el` on another site's page, which supplies the
  heading and the styling."
  [el]
  (rdom/render [app {:embedded? true}] el))
