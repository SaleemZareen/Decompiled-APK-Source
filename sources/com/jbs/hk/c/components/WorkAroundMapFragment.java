package com.jbs.hk.c.components;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.maps.SupportMapFragment;

/* JADX INFO: loaded from: classes2.dex */
public class WorkAroundMapFragment extends SupportMapFragment {
    private a g;

    public interface a {
        void a();
    }

    public class b extends FrameLayout {
        public b(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0 || action == 1) {
                WorkAroundMapFragment.this.g.a();
            }
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // com.google.android.gms.maps.SupportMapFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        b bVar = new b(getActivity());
        bVar.setBackgroundColor(getResources().getColor(R.color.transparent));
        ((ViewGroup) viewOnCreateView).addView(bVar, new ViewGroup.LayoutParams(-1, -1));
        return viewOnCreateView;
    }
}
