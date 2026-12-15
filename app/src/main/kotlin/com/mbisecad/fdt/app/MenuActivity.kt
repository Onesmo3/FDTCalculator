package com.mbisecad.fdt.app

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

/** Launcher: tests only. Everything else lives in the 3-dots header menu. */
class MenuActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(FdtColors.BACKGROUND)
            setPadding(0, 0, 0, dp(24))
        }
        root.fdtHeader(
            "FDT Calculator",
            "Sand Cone Method · tests",
        )

        root.fdtCard("Tests") {
            val row = LinearLayout(context).apply { orientation = LinearLayout.HORIZONTAL }
            addView(row)
            row.fdtButton("Single point", FdtButtonStyle.PRIMARY, weight = 1f) {
                open(MainActivity::class.java)
            }
            row.fdtButton("Worksheet", FdtButtonStyle.SECONDARY, weight = 1f) {
                open(WorksheetActivity::class.java)
            }
            addView(TextView(context).apply {
                text = "Single point: hole moja. Worksheet: holes nyingi → Xn/Xo/Xs/Xmin.".loc()
                textSize = FdtType.CAPTION
                setTextColor(FdtColors.MUTED)
                setPadding(dp(4), dp(8), dp(4), dp(4))
            })
        }

        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun open(activity: Class<*>) {
        startActivity(Intent(this, activity))
    }
}
