package com.hxsay.device.utils;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;

import static com.hxsay.device.utils.Graphic.TYPE_CROSS;
import static com.hxsay.device.utils.Graphic.TYPE_TRACK;

public class GraphicsTest {
    public static void main(String[] args) {
        Graphic root = new Graphic(TYPE_TRACK);
        Graphic cross1 = new Graphic(TYPE_CROSS);
        Graphic t31 = new Graphic(TYPE_TRACK);
        root.connect(root.getOutPoint(), cross1, cross1.getInPoint());
        root.connect(root.getOutPoint(), t31, t31.getInPoint());
        Graphic cross2 = new Graphic(TYPE_CROSS);
        cross1.connect(cross1.getOutPoint(), cross2, cross2.getInPoint());

        Graphic t2 = new Graphic(TYPE_TRACK);
        Graphic t3 = new Graphic(TYPE_TRACK);
        Graphic t4 = new Graphic(TYPE_TRACK);
        t2.connect(t2.getOutPoint(), t3, t3.getInPoint());
        t3.connect(t3.getOutPoint(), t4, t4.getInPoint());
        cross2.connect(cross2.getOutPoint(), t2, t2.getInPoint());

        Graphic t5 = new Graphic(TYPE_TRACK);
        Graphic cross3 = new Graphic(TYPE_TRACK);
        cross3.connect(cross3.getCrossPoint(), t5, t5.getInPoint());

        Graphic t21 = new Graphic(TYPE_TRACK);
        Graphic t22 = new Graphic(TYPE_TRACK);
        cross2.connect(cross2.getOutPoint(), t21, t21.getInPoint());
        t21.connect(t21.getOutPoint(), t22, t22.getInPoint());
        t22.connect(t22.getInPoint(), cross3, cross3.getInPoint());

        Graphic cross4 = new Graphic(TYPE_CROSS);
        t31.connect(t31.getOutPoint(), cross4, cross4.getInPoint());
        Graphic t32 = new Graphic(TYPE_TRACK);
        Graphic t33 = new Graphic(TYPE_TRACK);
        cross4.connect(cross4.getOutPoint(), t32, t32.getInPoint());
        t32.connect(t32.getOutPoint(), t33, t33.getInPoint());

        Graphic cross5 = new Graphic(TYPE_CROSS);
        t33.connect(t33.getOutPoint(), cross5, cross5.getInPoint());

        Graphic t41 = new Graphic(TYPE_TRACK);
        Graphic t42 = new Graphic(TYPE_TRACK);
        Graphic t43 = new Graphic(TYPE_TRACK);

        cross4.connect(cross4.getCrossPoint(), t41, t41.getInPoint());
        t41.connect(t41.getOutPoint(), t42, t42.getInPoint());
        t42.connect(t42.getOutPoint(), t43, t43.getInPoint());
        t43.connect(t43.getInPoint(), cross5, cross5.getCrossPoint());

        String string = JSONObject.toJSONString(root);

        System.out.println(string);

    }
}
