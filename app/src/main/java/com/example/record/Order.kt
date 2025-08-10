package com.example.record

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity
open class Order:Serializable {
    @PrimaryKey
    var id: Int = 0
    @ColumnInfo(name = "openPrice")
    var openPrice: Float=0f
    @ColumnInfo(name = "closePrice")
    var closePrice:Float=0f
    @ColumnInfo(name = "status")
    var status:Int=0
    @ColumnInfo(name = "resistancePrice")
    var resistancePrice:Float=0f
    @ColumnInfo(name = "supportPrice")
    var supportPrice: Float =0f
    @ColumnInfo(name = "targetProfit")
    var targetProfit:Float=0f
    @ColumnInfo(name = "stopLoss")
    var stopLoss: Float=0f
    @ColumnInfo(name = "profitCostRatio")
    var profitCostRatio:Float=0f
    @ColumnInfo(name = "closeReason")
    var closeReason: String =""
    @ColumnInfo(name = "result")
    var result:String =""
    @ColumnInfo(name = "openImage")
    var openImage:String =""
    @ColumnInfo(name = "closeImage")
    var closeImage:String =""
    @ColumnInfo(name = "createTime")
    var createTime:Long =0L
    @ColumnInfo(name = "closeTime")
    var closeTime:Long =0L
    @ColumnInfo(name = "updateTime")
    var updateTime:Long =0L
    @ColumnInfo(name = "openReason")
    var openReason:String =""

    @ColumnInfo(name = "orderNumber")
    var orderNumber:Long =0L

    @ColumnInfo(name = "t1")
    var t1:String =""
    @ColumnInfo(name = "t2")
    var t2:String =""
    @ColumnInfo(name = "t3")
    var t3:String =""

    @ColumnInfo(name = "l1")
    var l1:Long =0L
    @ColumnInfo(name = "l2")
    var l2:Long =0L
}
