# Part B

1. In Sighting, make the fields private or protected and add getters. Then answer in ANSWERS.md: what did
   `private` buy you that Python's `_sightings` naming convention did not?

Because of Java's access modifiers I gained a defensive code which allowed me to not have to follow the convention. Meaning the fields are truly private and protected

2. FieldNotebook must compose its list, not inherit it. Then write two sentences on what would go wrong if
   FieldNotebook extends ArrayList<Sighting>. Be specific, name a method that would become available and
   should not be.

It would make flexibility of the FieldNoteBook class very limited due to inheritance hierarchies. Which does not pass the IS-A-test. remove and addAll method would then become available breaking the object contract of a FieldNotebook as Sightings could be arbitrarily added or removed.

3. Add a describeAll() method to FieldNotebook that loops over List<Sighting> calling describe(). One call
   site, three different outputs. In ANSWERS.md, name the mechanism that makes that work and explain where
   the decision is made (compile time or run time?).

This is compile time as Java statistically types during compile. this is an example of composition and delegation.

4. Add a second implementer of Describable that is not a Sighting — e.g. a WeatherNote. Add it to
   describeAll()'s handling without changing Sighting at all. This is the moment "program to an interface"
   stops being a slogan

We should have programmed to the Describable interface for all things in the FieldNotebook. But by not doing this, we have coupled FieldNotebook to Sightings, and made it hard to add the WeatherNote as another Observable.

5. Where it is (class and method)

Code is in BirdSighting class, to be more specific describe() method. describe() method decides whether the bird was heard or seen and then builds a description using that information.

6. What breaks when the program grows: be concrete, invent a plausible new requirement

A pluasible new requirement would be to have bird sighting have multiple ways of being observed, like seen, heard, or photos. But adding photos would mean the boolean would not be enough so we would have to add more variables and more complex conditions to handle the new option.

7. Your guess at how you would fix it, in plain English, no pattern names required

What I think I would do is replace the true/false option and find a way to store the observation type. So that describe () could use that value instead of deciding between just heard and seen.