# Jaikin — Chaikin's Algorithm

A small Java Swing app that lets you draw control points on a canvas and
watch Chaikin's corner-cutting algorithm smooth them step by step, animated.

## What it does

- Click with the **left mouse button** to place control points (drawn as red dots).
- Press **Enter** to start the animation:
  - 1 point → just shows the point, no animation.
  - 2 points → draws a straight line between them.
  - 3+ points → cycles through Chaikin's algorithm from step 0 to step 7, then loops back to 0.
- Press **C** to clear the canvas and start over.
- Press **Escape** to close the window.

## How Chaikin's algorithm works (short version)

For every pair of consecutive points `p1` and `p2`, two new points are created:

- `Q = 0.75*p1 + 0.25*p2`
- `R = 0.25*p1 + 0.75*p2`

The original first and last points are kept as-is, so the curve stays
anchored to where it starts and ends. Repeating this process a few times
turns the sharp polyline into a smooth curve.

## Tech notes

- Built with Java Swing (`JPanel`, `Graphics2D`).
- Points and the current animation frame are stored in `List<Point>`, redrawn
  every frame using `paintComponent`.
- The animation runs on a background `Thread`, which calls `repaint()` on the
  UI thread via `SwingUtilities.invokeLater`.

## Run it

```bash
javac helpers/Myinterface.java
java helpers.Myinterface
```

(Adjust the command if you're launching it from a `Main` class instead.)

## Resources

- [Chaikin's Algorithm — reference PDF](https://www.cs.unc.edu/~dm/UNC/COMP258/LECTURES/Chaikins-Algorithm.pdf)
- [Example video](https://youtu.be/PbB2eKnA2QI)