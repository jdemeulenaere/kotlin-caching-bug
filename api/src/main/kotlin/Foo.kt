package org.example.foo

interface Foo {
    val foo: String

    // To reproduce the bug:
    //   1. Run `./gradlew build`
    //   2. Uncomment `bar` without implementing it in FooImpl.kt
    //   3. Run `./gradlew build` again

    // val bar: String
}
