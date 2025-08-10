package com.example.record

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.record.ui.TextWatcherAdapter

class RecordDetailActivity: AppCompatActivity() {


    companion object{
        val DATA ="DATA"
        val TYPE ="type"
        val READ_ONLY =1
        val WRITE_ONLY =2
        val READ_AND_WRITE=3
    }
    lateinit var currentOrder :Order
    var type :Int = 0

    lateinit var openPrice :EditText
    lateinit var closePrice :EditText
    lateinit var supportPrice :EditText
    lateinit var resistancePrice :EditText
    lateinit var targetProfit :EditText
    lateinit var stopLoss :EditText
    lateinit var profitCostRatio :EditText
    lateinit var orderNumber :EditText
    lateinit var closeReason :EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_record_detail)
        currentOrder = intent.getSerializableExtra(DATA) as Order
        type = intent.getIntExtra(TYPE,0)

        findViewById<View>(R.id.tv_save).setOnClickListener {
            if(type == WRITE_ONLY){
                DBHandler.dbHandler.insert(currentOrder){
                    Toast.makeText(baseContext,"保存成功",Toast.LENGTH_SHORT).show()

                }
            }
            if (type == READ_AND_WRITE){
                DBHandler.dbHandler.update(currentOrder){
                    Toast.makeText(baseContext,"保存成功",Toast.LENGTH_SHORT).show()
                }
            }

        }
        if(type == READ_ONLY){
            findViewById<View>(R.id.tv_save).visibility = View.GONE
        }else{
            findViewById<View>(R.id.tv_save).visibility = View.VISIBLE
        }

        openPrice = findViewById<EditText>(R.id.open_price)
        closePrice = findViewById<EditText>(R.id.close_price)
        supportPrice = findViewById<EditText>(R.id.support_price)
        resistancePrice = findViewById<EditText>(R.id.resistance_price)
        targetProfit = findViewById<EditText>(R.id.target_profit)
        stopLoss = findViewById<EditText>(R.id.stop_loss)
        profitCostRatio = findViewById<EditText>(R.id.profit_cost_ratio)
        orderNumber = findViewById<EditText>(R.id.order_number)
        closeReason= findViewById<EditText>(R.id.close_reason)

        openPrice.setText("${currentOrder.openPrice}")
        closePrice.setText("${currentOrder.closePrice}")
        supportPrice.setText("${currentOrder.supportPrice}")
        resistancePrice.setText("${currentOrder.resistancePrice}")
        targetProfit.setText("${currentOrder.targetProfit}")
        stopLoss.setText("${currentOrder.stopLoss}")
        profitCostRatio.setText("${currentOrder.profitCostRatio}")
        orderNumber.setText("${currentOrder.orderNumber}")
        closeReason.setText("${currentOrder.closeReason}")
//        openPrice.setText("${currentOrder.openPrice}")


        openPrice.addTextChangedListener(TextWatcherAdapter{
            currentOrder.openPrice = it.toFloatDefault()
        })

        openPrice.addTextChangedListener(TextWatcherAdapter{
            currentOrder.openPrice = it.toFloatDefault()
        })
        closePrice.addTextChangedListener(TextWatcherAdapter{
            currentOrder.closePrice = it.toFloatDefault()
        })
        supportPrice.addTextChangedListener(TextWatcherAdapter{
            currentOrder.supportPrice = it.toFloatDefault()
        })
        resistancePrice.addTextChangedListener(TextWatcherAdapter{
            currentOrder.resistancePrice = it.toFloatDefault()
        })
        targetProfit.addTextChangedListener(TextWatcherAdapter{
            currentOrder.targetProfit = it.toFloatDefault()
        })
        stopLoss.addTextChangedListener(TextWatcherAdapter{
            currentOrder.stopLoss = it.toFloatDefault()
        })
        profitCostRatio.addTextChangedListener(TextWatcherAdapter{
            currentOrder.profitCostRatio = it.toFloatDefault()
        })
        orderNumber.addTextChangedListener(TextWatcherAdapter{
            currentOrder.orderNumber = it.toLongDefault()
        })

        closeReason.addTextChangedListener(TextWatcherAdapter{
            currentOrder.closeReason = it
        })

    }
}

fun String.toFloatDefault():Float{
    return this.toFloatOrNull()?:0f
}

fun String.toLongDefault():Long{
    return this.toLongOrNull()?:0L
}

fun String.toIntDefault():Int{
    return this.toIntDefault()?:0
}