import java.awt.Button
import javax.swing.JFrame
import javax.swing.SwingUtilities
import java.awt.Color.black
import java.awt.Color.white

fun main() {

    val width = 500
    val height = 400


    SwingUtilities.invokeLater {


        val button = Button("Press")
        val frame = JFrame("HELLO THERE")

        button.setSize(150,80)
        button.setLocation(170,150)
        button.background = black
        button.foreground = white
        button.isFocusable = false
        button.addActionListener {

            val f = funk()//Calling the funk.java file
            f.say_Goose()

        }

        frame.defaultCloseOperation = JFrame.DO_NOTHING_ON_CLOSE
        frame.isResizable = false
        frame.setSize(width,height)
        frame.contentPane.background = black
        frame.layout = null
        frame.setLocationRelativeTo(null)
        frame.add(button)
        frame.isVisible = true

    }

}
