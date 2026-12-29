package com.jbs.hk.c.k;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.snackbar.Snackbar;
import com.jbs.hk.c.R;

/* JADX INFO: compiled from: SnackBarUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: compiled from: SnackBarUtils.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.jbs.hk.c.c.b f11163f;
        final /* synthetic */ com.jbs.hk.c.helper.i g;

        a(com.jbs.hk.c.c.b bVar, com.jbs.hk.c.helper.i iVar) {
            this.f11163f = bVar;
            this.g = iVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f11163f.a(this.g.Q().get("branch_id"));
        }
    }

    /* JADX INFO: compiled from: SnackBarUtils.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: compiled from: SnackBarUtils.java */
    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Snackbar f11164f;

        c(Snackbar snackbar) {
            this.f11164f = snackbar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f11164f.s();
        }
    }

    public static void a(View view, String str, int i) {
        Snackbar snackbarY = Snackbar.Y(view, str, i);
        View viewB = snackbarY.B();
        TextView textView = (TextView) viewB.findViewById(R.id.snackbar_text);
        textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_done_white_24dp, 0, 0, 0);
        textView.setCompoundDrawablePadding(10);
        textView.setGravity(16);
        textView.setPadding(10, 10, 0, 0);
        textView.setCompoundDrawablePadding(10);
        viewB.setBackgroundColor(view.getResources().getColor(R.color.colorPrimaryDark));
        textView.setTextColor(-1);
        snackbarY.O();
    }

    public static Snackbar b(View view, String str, int i) {
        Snackbar snackbarY = Snackbar.Y(view, str, -2);
        View viewB = snackbarY.B();
        TextView textView = (TextView) viewB.findViewById(R.id.snackbar_text);
        textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_warning_white_24dp, 0, 0, 0);
        textView.setPadding(10, 10, 0, 0);
        textView.setGravity(16);
        textView.setCompoundDrawablePadding(10);
        viewB.setBackgroundColor(view.getResources().getColor(R.color.hk_black));
        textView.setTextColor(-1);
        snackbarY.b0(-1);
        snackbarY.a0("DISMISS", new c(snackbarY));
        snackbarY.O();
        return snackbarY;
    }

    public static void c(View view, String str, int i) {
        Snackbar snackbarY = Snackbar.Y(view, str, i);
        View viewB = snackbarY.B();
        TextView textView = (TextView) viewB.findViewById(R.id.snackbar_text);
        textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_warning_white_24dp, 0, 0, 0);
        textView.setPadding(10, 10, 0, 0);
        textView.setGravity(16);
        textView.setCompoundDrawablePadding(10);
        viewB.setBackgroundColor(view.getResources().getColor(R.color.red));
        textView.setTextColor(-1);
        snackbarY.O();
    }

    public static void d(Context context, View view, String str, int i) {
        new com.jbs.hk.c.helper.i(context);
        Snackbar snackbarY = Snackbar.Y(view, str, i);
        View viewB = snackbarY.B();
        TextView textView = (TextView) viewB.findViewById(R.id.snackbar_text);
        textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_warning_white_24dp, 0, 0, 0);
        textView.setPadding(10, 10, 0, 0);
        textView.setGravity(16);
        textView.setCompoundDrawablePadding(10);
        viewB.setBackgroundColor(view.getResources().getColor(R.color.red));
        textView.setTextColor(-1);
        snackbarY.b0(context.getResources().getColor(R.color.white));
        snackbarY.a0("RETRY", new b());
        snackbarY.O();
    }

    public static void e(Context context, View view, String str, int i, com.jbs.hk.c.c.b bVar, TextView textView) {
        com.jbs.hk.c.helper.i iVar = new com.jbs.hk.c.helper.i(context);
        Snackbar snackbarY = Snackbar.Y(view, str, i);
        View viewB = snackbarY.B();
        TextView textView2 = (TextView) viewB.findViewById(R.id.snackbar_text);
        textView2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_warning_white_24dp, 0, 0, 0);
        textView2.setPadding(10, 10, 0, 0);
        textView2.setGravity(16);
        textView2.setCompoundDrawablePadding(10);
        viewB.setBackgroundColor(view.getResources().getColor(R.color.red));
        textView2.setTextColor(-1);
        snackbarY.b0(context.getResources().getColor(R.color.white));
        snackbarY.a0("RETRY", new a(bVar, iVar));
        snackbarY.O();
    }
}
