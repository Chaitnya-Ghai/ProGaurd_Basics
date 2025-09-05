package chaitnya.healthtick.progaurd.interfaceImpl

import chaitnya.healthtick.progaurd.FakeInterface

class SecondImpl: FakeInterface {
    override fun getCustomMessage(): String {
        return "second impl"
    }
}