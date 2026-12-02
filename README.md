# Java method dispatch

## Binding, Overriding, and Overloading

Java coursework contrasting static method resolution with instance-method dispatch and overload selection.

## Educational provenance and attribution

This README documents the existing coursework in the sanalif repository `105223004_AP9`. The original repository identifier preserves the Ikhsan / 105223004 assignment context; it is not a new authorship claim. Existing source comments, educational examples, and any original attributions remain the author’s work. Exact institutional or sole-author attribution has not been independently verified. The original assignment identifier is retained for provenance; no license grant is made by this documentation.

No existing README was present in the collected snapshot.

## Files and behavior

- `binding/Main.java`: Animal.suara demonstrates a static call; an Animal reference holding a Dog invokes the overridden makan method. Entry point: binding.Main.
- `overriding/Main.java`: Dog overrides suara and overloads makan with two parameters while inheriting the one-parameter version. Entry point: overriding.Main.

## Installation and run status

No installation or run procedure has been verified for this snapshot. Executable setup commands are intentionally withheld from this draft. Review the requirements and known limitations first; an isolated build or preview is needed before publishing a tested procedure.

## Known limitations

The comment describing a static call through an instance as wrong needs nuance: Java permits it, but class-qualified calls are clearer and do not imply dynamic dispatch. Parameter spelling could be improved. No tests were found.

## Audit scope

Static inspection of the downloaded default branch (`main`) only. Other branches and Git history were not scanned. Source was not compiled or executed, dependencies were not installed, and no runtime results are claimed. This README is a local draft for review; the original repository and source files were not modified.
## Repository identity

Current repository: `sanalif/java-method-dispatch`. Original repository identifier: `105223004_AP9`. The original coursework context and contribution history are retained.
