(ns tic-tac-toe.state
  (:require [reagent.core :as r]))

(def initial-state {:current-screen  :mode-selection
                    :mode            nil
                    :board           nil
                    :first-ai-level  nil
                    :second-ai-level nil
                    :player          :x
                    :human?          true
                    :game-state      :in-progress
                    :ui              :gui})

(defonce state (r/atom initial-state))

(defn reset-state! [state]
  (reset! state initial-state))
