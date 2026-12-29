package androidx.fragment.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: compiled from: ListFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class x extends Fragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f1702f = new Handler();
    private final Runnable g = new a();
    private final AdapterView.OnItemClickListener h = new b();
    ListAdapter i;
    ListView j;
    View k;
    TextView l;
    View m;
    View n;
    CharSequence o;
    boolean p;

    /* JADX INFO: compiled from: ListFragment.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListView listView = x.this.j;
            listView.focusableViewAvailable(listView);
        }
    }

    /* JADX INFO: compiled from: ListFragment.java */
    class b implements AdapterView.OnItemClickListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            x.this.B((ListView) adapterView, view, i, j);
        }
    }

    private void A() {
        if (this.j != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ListView) {
            this.j = (ListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(16711681);
            this.l = textView;
            if (textView == null) {
                this.k = view.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.m = view.findViewById(16711682);
            this.n = view.findViewById(16711683);
            View viewFindViewById = view.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById != null) {
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
            }
            ListView listView = (ListView) viewFindViewById;
            this.j = listView;
            View view2 = this.k;
            if (view2 != null) {
                listView.setEmptyView(view2);
            } else {
                CharSequence charSequence = this.o;
                if (charSequence != null) {
                    this.l.setText(charSequence);
                    this.j.setEmptyView(this.l);
                }
            }
        }
        this.p = true;
        this.j.setOnItemClickListener(this.h);
        ListAdapter listAdapter = this.i;
        if (listAdapter != null) {
            this.i = null;
            D(listAdapter);
        } else if (this.m != null) {
            F(false, false);
        }
        this.f1702f.post(this.g);
    }

    private void F(boolean z, boolean z2) {
        A();
        View view = this.m;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.p == z) {
            return;
        }
        this.p = z;
        if (z) {
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
                this.n.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            } else {
                view.clearAnimation();
                this.n.clearAnimation();
            }
            this.m.setVisibility(8);
            this.n.setVisibility(0);
            return;
        }
        if (z2) {
            view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            this.n.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.n.clearAnimation();
        }
        this.m.setVisibility(0);
        this.n.setVisibility(8);
    }

    public void B(ListView listView, View view, int i, long j) {
    }

    public void C(CharSequence charSequence) {
        A();
        TextView textView = this.l;
        if (textView == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        textView.setText(charSequence);
        if (this.o == null) {
            this.j.setEmptyView(this.l);
        }
        this.o = charSequence;
    }

    public void D(ListAdapter listAdapter) {
        boolean z = this.i != null;
        this.i = listAdapter;
        ListView listView = this.j;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (this.p || z) {
                return;
            }
            F(true, requireView().getWindowToken() != null);
        }
    }

    public void E(boolean z) {
        F(z, true);
    }

    public void G(boolean z) {
        F(z, false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextRequireContext, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(contextRequireContext);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextRequireContext);
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f1702f.removeCallbacks(this.g);
        this.j = null;
        this.p = false;
        this.n = null;
        this.m = null;
        this.k = null;
        this.l = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        A();
    }
}
