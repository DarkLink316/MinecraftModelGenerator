# Minecraft Model Generator

## Table of Contents
1.  [Generator Settings](#generator-settings)
2.  [Creating A Model](#creating-a-model)
3.  [Model Providers](#model-providers)
4.  [Model Generators](#model-generators)
5.  [JSON Writer](#json-writer)
6.  [Texture Variables](#texture-variables)
7.  [Elements](#elements)
8.  [Element Rotation](#element-rotation)
9.  [Faces](#faces)
10. [Overrides](#overrides)
11. [Float3](#float3)

## Generator Settings
All the generator settings are public fields that can be modified
at any time. NAMESPACE refers to the namespace location of textures,
parent models, and override models. It does not include the colon.
OUTPUT refers to the output path relative to the location in which
the program is being run. VERSION refers to The version(s) that ar
being targeted. It is used for determining if overrides are still
necessary. The value "1.21.4+" will prevent overrides from being
added. Any other value will allow overrides. The method
getNAMESPACE() can be used to get NAMESPACE with a colon appended.

## Creating A Model
Models can be created using the BlockModelProvider() or
ItemModelProvider(). The object can then be modified to add
textures, elements, and faces. Models can be converted to a JSON
file by using the BlockModelGenerator or ItemModelGenerator
classes.

## Model Providers
Model providers store all the information for models. Only
BlockModelProvider and ItemModelProvider can be instantiated.
ModelProvider can be extended to create custom types of models if
necessary for modded resources.

## Model Generators
Model generators take their corresponding types of providers and
write all the data to a JSON file to create the model.
ModelGenerator has methods for data that is the same between blocks
and items. It can be extended for writing any custom generators for
modded resources.

## JSON Writer
The BufferedJSONWriter class is a buffered writer with extra
methods to help with writing in JSON format. The BufferedJSONWriter
can be used in place of a regular BufferedWriter when making a
custom generator.

## Texture Variables
Texture variables handle texture references for blocks and items.
Only BlockTextureVariable and ItemTextureVariable can be
instantiated. TextureVariable can be extended for creating any
custom texture variables for modded resources.

## Elements
Elements store the information for a single element of a model.
Only BlockElement and ItemElement can be instantiated. Element can
be extended to create custom elements for modded resources.

## Element Rotation
Rotations store the information about the rotation of a single
element. Only BlockRotation and ItemRotation can be instantiated.
Rotation can be extended to create custom rotations for modded
resources.

## Faces
Faces can be added to elements to add textures. However, not every
side of the element is required to have a face.

## Overrides
The Predicate class stores the information about a single item
override. An item model can have any number of overrides.

## Float3
The Float3 class stores 3 float values in a list. It is used
to store the values for transformations.