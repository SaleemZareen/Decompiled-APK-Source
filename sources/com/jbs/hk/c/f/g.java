package com.jbs.hk.c.f;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.jbs.hk.c.R;
import com.savvi.rangedatepicker.CalendarPickerView;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: CustomIntervalDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends androidx.fragment.app.b implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CalendarPickerView f10577f;
    private TextView g;
    private TextView h;

    private void A() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, 1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(2, -1);
        CalendarPickerView.g gVarH = this.f10577f.H(calendar2.getTime(), calendar.getTime());
        gVarH.a(CalendarPickerView.l.RANGE);
        gVarH.b(new Date());
    }

    private void B(View view) {
        this.f10577f = (CalendarPickerView) view.findViewById(R.id.calendar_view);
        this.h = (TextView) view.findViewById(R.id.btn_back);
        this.g = (TextView) view.findViewById(R.id.btn_apply);
    }

    private void C() {
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_apply /* 2131296399 */:
                getDialog().dismiss();
                break;
            case R.id.btn_back /* 2131296400 */:
                getDialog().dismiss();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_custom_interval, viewGroup, false);
        B(viewInflate);
        A();
        C();
        getDialog().getWindow().setBackgroundDrawableResource(R.drawable.round_shape_edittext);
        getDialog().getWindow().requestFeature(1);
        return viewInflate;
    }
}
