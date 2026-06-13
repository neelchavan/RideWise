RideWise is a console-based ride-sharing system (think a simplified Uber/Ola) built purely to demonstrate good Low-Level Design (LLD) in Java — not to be a real app.
What it does functionally:

Register riders and drivers
Match a rider to a driver using pluggable strategies (nearest, least active)
Calculate fares using pluggable pricing (default, peak hour)
Track a ride through its lifecycle: Requested → Assigned → Completed/Cancelled

What it's really about (the actual goal):

The functional features are just a vehicle to practise design principles — SOLID, Strategy Pattern, Composition over Inheritance, low coupling between services. The idea is that you should be able to swap in a new fare strategy or driver-matching algorithm without touching existing code.
Tech: Pure Java, no frameworks, no database — everything lives in memory. The only UI is a Scanner-based console menu.