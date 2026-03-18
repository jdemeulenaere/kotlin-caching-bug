package org.example.foo

fun foo(): Foo {
    // Note: The bug doesn't happen if we create a named `FooImpl` object instead.
    return object : Foo {
        override val foo: String = "foo"
    }
}
