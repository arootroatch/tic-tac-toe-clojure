(ns tic-tac-toe.app
  (:require [tic-tac-toe.render-screen :refer [render-screen]]
            [tic-tac-toe.state :refer [state reset-state!]]
            [tic-tac-toe.screens.mode-selection]
            [tic-tac-toe.screens.board-selection]
            [tic-tac-toe.screens.level-selection]
            [tic-tac-toe.screens.play]
            ))

(defn- game-over? [state]
  (and (= :play (:current-screen @state))
       (not= :in-progress (:game-state @state))))

(defn- reset-offered?
  "Reset is there whenever Restart isn't, except on the first screen, where
  there is nothing to go back to."
  [state]
  (not (or (= :mode-selection (:current-screen @state))
           (game-over? state))))

(defn app
  ([] (app {}))
  ([{:keys [embedded?]}]
   [:div#app-wrapper
    (when-not embedded? [:h1 "Tic-Tac-Toe"])
    (render-screen state)
    (when (reset-offered? state)
      [:button#reset {:on-click #(reset-state! state)} "Reset"])]))
