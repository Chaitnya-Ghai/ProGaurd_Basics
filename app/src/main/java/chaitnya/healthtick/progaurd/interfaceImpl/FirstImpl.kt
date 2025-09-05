package chaitnya.healthtick.progaurd.interfaceImpl

import chaitnya.healthtick.progaurd.FakeInterface

class FirstImpl : FakeInterface {
    override fun getCustomMessage(): String {
        return "first impl"
    }
}