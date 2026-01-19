package com.example.toucheventapp

import android.view.View
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.view.MotionEvent

class SingleTouchEventView : View {

    private var paint: Paint = Paint();
    private var path : Path = Path()
    constructor(context:Context):super(context) {
        paint.isAntiAlias = true
        paint.setColor(Color.BLACK)
        paint.strokeWidth = 6f
        paint.style = Paint.Style.STROKE
        paint.strokeJoin = Paint.Join.ROUND
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        val eventx: Float = event?.getX() as Float
        val eventy: Float = event?.getY() as Float

        when(event?.action) {
            MotionEvent.ACTION_DOWN -> {
                path.moveTo(eventx,eventy)
                return true
            }
            MotionEvent.ACTION_MOVE ->{
                path.lineTo(eventx,eventy)
            }
        }
        invalidate()

        return true
    }
    override fun onDraw(canvas: Canvas) {
        canvas.drawPath(path,paint)
    }
}