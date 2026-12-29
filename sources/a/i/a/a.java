package a.i.a;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: compiled from: CursorAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, a.i.a.b.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f516f;
    protected boolean g;
    protected Cursor h;
    protected Context i;
    protected int j;
    protected C0017a k;
    protected DataSetObserver l;
    protected a.i.a.b m;

    /* JADX INFO: renamed from: a.i.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CursorAdapter.java */
    private class C0017a extends ContentObserver {
        C0017a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            a.this.i();
        }
    }

    /* JADX INFO: compiled from: CursorAdapter.java */
    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f516f = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f516f = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z) {
        f(context, cursor, z ? 1 : 2);
    }

    @Override // a.i.a.b.a
    public void a(Cursor cursor) {
        Cursor cursorJ = j(cursor);
        if (cursorJ != null) {
            cursorJ.close();
        }
    }

    @Override // a.i.a.b.a
    public Cursor b() {
        return this.h;
    }

    @Override // a.i.a.b.a
    public abstract CharSequence c(Cursor cursor);

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i) {
        if ((i & 1) == 1) {
            i |= 2;
            this.g = true;
        } else {
            this.g = false;
        }
        boolean z = cursor != null;
        this.h = cursor;
        this.f516f = z;
        this.i = context;
        this.j = z ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i & 2) == 2) {
            this.k = new C0017a();
            this.l = new b();
        } else {
            this.k = null;
            this.l = null;
        }
        if (z) {
            C0017a c0017a = this.k;
            if (c0017a != null) {
                cursor.registerContentObserver(c0017a);
            }
            DataSetObserver dataSetObserver = this.l;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f516f || (cursor = this.h) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f516f) {
            return null;
        }
        this.h.moveToPosition(i);
        if (view == null) {
            view = g(this.i, this.h, viewGroup);
        }
        e(view, this.i, this.h);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.m == null) {
            this.m = new a.i.a.b(this);
        }
        return this.m;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f516f || (cursor = this.h) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.f516f && (cursor = this.h) != null && cursor.moveToPosition(i)) {
            return this.h.getLong(this.j);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f516f) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.h.moveToPosition(i)) {
            if (view == null) {
                view = h(this.i, this.h, viewGroup);
            }
            e(view, this.i, this.h);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (!this.g || (cursor = this.h) == null || cursor.isClosed()) {
            return;
        }
        this.f516f = this.h.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.h;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0017a c0017a = this.k;
            if (c0017a != null) {
                cursor2.unregisterContentObserver(c0017a);
            }
            DataSetObserver dataSetObserver = this.l;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.h = cursor;
        if (cursor != null) {
            C0017a c0017a2 = this.k;
            if (c0017a2 != null) {
                cursor.registerContentObserver(c0017a2);
            }
            DataSetObserver dataSetObserver2 = this.l;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.j = cursor.getColumnIndexOrThrow("_id");
            this.f516f = true;
            notifyDataSetChanged();
        } else {
            this.j = -1;
            this.f516f = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
