// Backlog
//
// Evan - Base UI scheme
//   - Finish initializeGrid(), startGame(), updateGrid(), and frame setup.
//   - Improve the 800x800 Swing layout and keep scoreLabel, panel, and the game grid aligned.
//   - Add or improve the main menu, grid-size input, replay flow, and quit behavior.
//   - Review restartGame() so timers, score, player, enemy, traps, coins, and grid state reset correctly.
//
// Evan - Wall and level algorithm
//   - Improve makeborder() and makewalls() to create fair, playable maps.
//   - Refine room generation and random wall/branch placement.
//   - Review othernextposition() and wrapping movement around the edges.
//   - Test trywall(), wall boundaries, and ensure the generated map leaves valid paths.
//
// Evan - Core movement and controls
//   - Maintain moveplayer(), otherjump(), setupControls(), and W/A/S/D key handling.
//   - Fix collision behavior with positions == 2 walls.
//   - Improve the Space jump to prevent jumping through walls or off the map.
//   - Review lastDirection and diagonal movement options in walldirections.
//
// Evan - Enemy code
//   - Maintain evilcreature(), findroute(), moveenemy(), and firebullet().
//   - Improve valid enemy spawning and make sure findroute() returns a reachable route.
//   - Debug enemy movement, the BFS route array, enemy collision, and firing direction.
//   - Fix bullet cleanup, wall destruction, player hit detection, lost state, and Timer shutdown.
//
// Bradley - Coins
//   - Improve makecoins() placement and prevent coins from appearing on walls or the player.
//   - Maintain coin collection in moveplayer() and otherjump().
//   - Change coin behavior or icons in updateGrid() while preserving coins[i] == 1 state.
//
// Bradley - Traps
//   - Improve maketraps() placement and prevent traps from overlapping walls or coins.
//   - Maintain trap collection, trap removal, slowUntil, and nextSlowMoveAt behavior.
//   - Make trap slowness, duration, and visual warning clearer in updateGrid().
//
// Bradley - Score
//   - Maintain the +10 coin and -5 trap score rules.
//   - Keep the score at zero or higher and update scoreLabel after every score change.
//   - Display the final score correctly in mainmenu() and reset it in restartGame().
//
// Bradley - Art and icons
//   - Replace or update coin.png and all the baez assets.
//   - Improve cell colors and icons for open tiles, walls, player, enemy, coins, traps, and bullets.
//   - Add enemy, bullet, trap, or coin artwork without changing the position and item arrays.
//
// Bradley - Movement polish and testing
//   - Test normal movement and two-cell jumps across all 8 directions.
//   - Verify that movement works with trap slowdown and wall collision.
//   - Add and run tests for coin collection, trap penalties, jumping, wrapping, and enemy spawning.
