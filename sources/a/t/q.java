package a.t;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TransitionSet.java */
/* JADX INFO: loaded from: classes.dex */
public class q extends m {
    int Q;
    private ArrayList<m> O = new ArrayList<>();
    private boolean P = true;
    boolean R = false;
    private int S = 0;

    /* JADX INFO: compiled from: TransitionSet.java */
    class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f728a;

        a(q qVar, m mVar) {
            this.f728a = mVar;
        }

        @Override // a.t.m.f
        public void e(m mVar) {
            this.f728a.f0();
            mVar.a0(this);
        }
    }

    /* JADX INFO: compiled from: TransitionSet.java */
    static class b extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        q f729a;

        b(q qVar) {
            this.f729a = qVar;
        }

        @Override // a.t.n, a.t.m.f
        public void a(m mVar) {
            q qVar = this.f729a;
            if (qVar.R) {
                return;
            }
            qVar.o0();
            this.f729a.R = true;
        }

        @Override // a.t.m.f
        public void e(m mVar) {
            q qVar = this.f729a;
            int i = qVar.Q - 1;
            qVar.Q = i;
            if (i == 0) {
                qVar.R = false;
                qVar.t();
            }
            mVar.a0(this);
        }
    }

    private void D0() {
        b bVar = new b(this);
        Iterator<m> it = this.O.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.Q = this.O.size();
    }

    private void u0(m mVar) {
        this.O.add(mVar);
        mVar.w = this;
    }

    @Override // a.t.m
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public q i0(TimeInterpolator timeInterpolator) {
        this.S |= 1;
        ArrayList<m> arrayList = this.O;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.O.get(i).i0(timeInterpolator);
            }
        }
        super.i0(timeInterpolator);
        return this;
    }

    public q B0(int i) {
        if (i == 0) {
            this.P = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
            }
            this.P = false;
        }
        return this;
    }

    @Override // a.t.m
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public q n0(long j) {
        super.n0(j);
        return this;
    }

    @Override // a.t.m
    public void Y(View view) {
        super.Y(view);
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            this.O.get(i).Y(view);
        }
    }

    @Override // a.t.m
    public void d0(View view) {
        super.d0(view);
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            this.O.get(i).d0(view);
        }
    }

    @Override // a.t.m
    protected void f0() {
        if (this.O.isEmpty()) {
            o0();
            t();
            return;
        }
        D0();
        if (this.P) {
            Iterator<m> it = this.O.iterator();
            while (it.hasNext()) {
                it.next().f0();
            }
            return;
        }
        for (int i = 1; i < this.O.size(); i++) {
            this.O.get(i - 1).a(new a(this, this.O.get(i)));
        }
        m mVar = this.O.get(0);
        if (mVar != null) {
            mVar.f0();
        }
    }

    @Override // a.t.m
    public /* bridge */ /* synthetic */ m g0(long j) {
        z0(j);
        return this;
    }

    @Override // a.t.m
    public void h(s sVar) {
        if (P(sVar.f734b)) {
            for (m mVar : this.O) {
                if (mVar.P(sVar.f734b)) {
                    mVar.h(sVar);
                    sVar.f735c.add(mVar);
                }
            }
        }
    }

    @Override // a.t.m
    public void h0(m.e eVar) {
        super.h0(eVar);
        this.S |= 8;
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            this.O.get(i).h0(eVar);
        }
    }

    @Override // a.t.m
    void k(s sVar) {
        super.k(sVar);
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            this.O.get(i).k(sVar);
        }
    }

    @Override // a.t.m
    public void k0(g gVar) {
        super.k0(gVar);
        this.S |= 4;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                this.O.get(i).k0(gVar);
            }
        }
    }

    @Override // a.t.m
    public void l(s sVar) {
        if (P(sVar.f734b)) {
            for (m mVar : this.O) {
                if (mVar.P(sVar.f734b)) {
                    mVar.l(sVar);
                    sVar.f735c.add(mVar);
                }
            }
        }
    }

    @Override // a.t.m
    public void m0(p pVar) {
        super.m0(pVar);
        this.S |= 2;
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            this.O.get(i).m0(pVar);
        }
    }

    @Override // a.t.m
    String p0(String str) {
        String strP0 = super.p0(str);
        for (int i = 0; i < this.O.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strP0);
            sb.append("\n");
            sb.append(this.O.get(i).p0(str + "  "));
            strP0 = sb.toString();
        }
        return strP0;
    }

    @Override // a.t.m
    /* JADX INFO: renamed from: q */
    public m clone() {
        q qVar = (q) super.clone();
        qVar.O = new ArrayList<>();
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            qVar.u0(this.O.get(i).clone());
        }
        return qVar;
    }

    @Override // a.t.m
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public q a(m.f fVar) {
        super.a(fVar);
        return this;
    }

    @Override // a.t.m
    protected void s(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        long jF = F();
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            m mVar = this.O.get(i);
            if (jF > 0 && (this.P || i == 0)) {
                long jF2 = mVar.F();
                if (jF2 > 0) {
                    mVar.n0(jF2 + jF);
                } else {
                    mVar.n0(jF);
                }
            }
            mVar.s(viewGroup, tVar, tVar2, arrayList, arrayList2);
        }
    }

    @Override // a.t.m
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public q c(View view) {
        for (int i = 0; i < this.O.size(); i++) {
            this.O.get(i).c(view);
        }
        super.c(view);
        return this;
    }

    public q t0(m mVar) {
        u0(mVar);
        long j = this.h;
        if (j >= 0) {
            mVar.g0(j);
        }
        if ((this.S & 1) != 0) {
            mVar.i0(w());
        }
        if ((this.S & 2) != 0) {
            mVar.m0(B());
        }
        if ((this.S & 4) != 0) {
            mVar.k0(A());
        }
        if ((this.S & 8) != 0) {
            mVar.h0(v());
        }
        return this;
    }

    public m v0(int i) {
        if (i < 0 || i >= this.O.size()) {
            return null;
        }
        return this.O.get(i);
    }

    public int w0() {
        return this.O.size();
    }

    @Override // a.t.m
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public q a0(m.f fVar) {
        super.a0(fVar);
        return this;
    }

    @Override // a.t.m
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public q b0(View view) {
        for (int i = 0; i < this.O.size(); i++) {
            this.O.get(i).b0(view);
        }
        super.b0(view);
        return this;
    }

    public q z0(long j) {
        ArrayList<m> arrayList;
        super.g0(j);
        if (this.h >= 0 && (arrayList = this.O) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.O.get(i).g0(j);
            }
        }
        return this;
    }
}
