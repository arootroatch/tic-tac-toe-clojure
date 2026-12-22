(ns tic-tac-toe.app-spec
  (:require-macros [speclj.core :refer [should= it describe before context]]
                   [c3kit.wire.spec-helperc :refer [should-not-select should-select]])
  (:require
    [speclj.core]
    [c3kit.wire.spec-helper :as wire]
    [tic-tac-toe.app :as sut]
    [tic-tac-toe.state :as state]))

(describe "app"
  (wire/with-root-dom)
  (before
    (state/reset-state! state/state)
    (wire/render [sut/app]))

  (it "renders parent div"
    (should-select "#app-wrapper"))

  (it "renders mode-selection screen to start"
    (should-select "#mode-selection"))

  (it "renders ttt heading"
    (should= "Tic-Tac-Toe" (wire/text "#app-wrapper h1")))

  (it "leaves out the heading when embedded in another page"
    (wire/render [sut/app {:embedded? true}])
    (should-select "#app-wrapper")
    (should-not-select "#app-wrapper h1"))

  (context "reset"
    (it "isn't offered on the first screen, where it would do nothing"
      (should-not-select "#reset"))

    (it "is offered on the later selection screens"
      (doseq [screen [:board-selection :first-level-selection :second-level-selection]]
        (swap! state/state assoc :current-screen screen)
        (wire/flush)
        (should-select "#reset")
        (should= "Reset" (wire/text "#reset"))))

    (it "is offered while a game is in progress"
      (swap! state/state assoc :current-screen :play :board [1 2 3 4 5 6 7 8 9] :mode 1)
      (wire/flush)
      (should-select "#reset"))

    (it "gives way to restart once the game is over"
      (swap! state/state assoc :current-screen :play :board [:x :x :x :o :o 6 7 8 9] :mode 1
             :game-state "X wins!")
      (wire/flush)
      (should-select "#restart")
      (should-not-select "#reset"))

    (it "goes back to the first screen with a fresh game"
      (swap! state/state assoc :current-screen :play :board [:x 2 3 4 5 6 7 8 9] :mode 1 :player :o)
      (wire/flush)
      (wire/click! "#reset")
      (should= state/initial-state @state/state)
      (should-select "#mode-selection"))))
