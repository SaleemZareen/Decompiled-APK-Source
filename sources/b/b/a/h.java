package b.b.a;

import java.util.ArrayList;

/* JADX INFO: compiled from: BubbleShowCaseSequence.kt */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<f> f2155a;

    /* JADX INFO: compiled from: BubbleShowCaseSequence.kt */
    public static final class a implements o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2157b;

        a(int i) {
            this.f2157b = i;
        }

        @Override // b.b.a.o
        public void onDismiss() {
            h.this.d(this.f2157b + 1);
        }
    }

    public h() {
        ArrayList<f> arrayList = new ArrayList<>();
        this.f2155a = arrayList;
        arrayList.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(int i) {
        if (i >= this.f2155a.size()) {
            return;
        }
        if (i == 0) {
            this.f2155a.get(i).x(true);
            this.f2155a.get(i).y(false);
        } else if (i == this.f2155a.size() - 1) {
            this.f2155a.get(i).x(false);
            this.f2155a.get(i).y(true);
        } else {
            this.f2155a.get(i).x(false);
            this.f2155a.get(i).y(false);
        }
        f fVar = this.f2155a.get(i);
        fVar.A(new a(i));
        fVar.B();
    }

    public final h b(f fVar) {
        kotlin.n.c.f.c(fVar, "bubbleShowCaseBuilder");
        this.f2155a.add(fVar);
        return this;
    }

    public final void c() {
        d(0);
    }
}
