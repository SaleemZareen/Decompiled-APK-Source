package b.d.b.a.b.c.a.a;

import android.accounts.AccountManager;
import android.content.Context;
import b.d.b.a.d.x;

/* JADX INFO: compiled from: GoogleAccountManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public a(AccountManager accountManager) {
        x.d(accountManager);
    }

    public a(Context context) {
        this(AccountManager.get(context));
    }
}
