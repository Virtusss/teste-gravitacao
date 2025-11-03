package body

import java.awt.Graphics

/**
 * Manages all the celestial bodies in the simulation.
 */
class BodyManager {
    /**
     * The global time of the simulation, in ticks.
     */
    var globalTime = 0
    /**
     * A list of all the bodies in the simulation.
     */
    var bodyArray = arrayListOf<Body>()

    /**
     * Updates all the bodies in the simulation.
     */
    fun tick() {
        for(body in bodyArray) {
            for(other in bodyArray)
                if (body!=other) {
                    body.applyForce(other)
                    body.shouldMove(other)
                    body.isMouseAboveMe()
                }
                body.tick()
        }

    }

    /**
     * Renders all the bodies in the simulation.
     *
     * @param g The Graphics object to use for rendering.
     */
    fun render(g: Graphics) {
        for(body in bodyArray) {
            body.render(g)
        }
    }
}