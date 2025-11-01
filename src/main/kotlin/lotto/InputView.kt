package lotto

import camp.nextstep.edu.missionutils.Console

object InputView {
    private const val DELIMITER = ","

    fun readPurchaseAmount(): Int {
        println("구입금액을 입력해 주세요.")
        return readAndValidate { input ->
            input.toInt()
        }
    }

    fun readWinningNumbers(): Lotto {
        println("\n당첨 번호를 입력해 주세요.")
        return readAndValidate { input ->
            val numbers = input.split(DELIMITER).map { it.trim().toInt() }
            Lotto(numbers)
        }
    }

    fun readBonusNumber(): Int {
        println("\n보너스 번호를 입력해 주세요.")
        return readAndValidate { input ->
            input.toInt()
        }
    }

    private fun <T> readAndValidate(transform: (String) -> T): T {
        while (true) {
            try {
                return transform(Console.readLine())
            } catch (e: IllegalArgumentException) {
                println(e.message)
            } catch (e: NumberFormatException) {
                println("[ERROR] 숫자를 입력해야 합니다.")
            }
        }
    }
}
