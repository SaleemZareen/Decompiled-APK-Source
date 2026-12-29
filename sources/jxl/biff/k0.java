package jxl.biff;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: WorkspaceInformationRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class k0 extends l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11865f;

    static {
        jxl.common.b.a(k0.class);
    }

    public k0() {
        super(i0.E);
        this.f11862c = 1217;
    }

    public void A(boolean z) {
        this.f11863d = true;
    }

    public void B(boolean z) {
        this.f11865f = z;
    }

    public void C(boolean z) {
        this.f11863d = true;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[2];
        if (this.f11865f) {
            this.f11862c |= 256;
        }
        if (this.f11863d) {
            this.f11862c |= 1024;
        }
        if (this.f11864e) {
            this.f11862c |= RecyclerView.l.FLAG_MOVED;
        }
        d0.f(this.f11862c, bArr, 0);
        return bArr;
    }
}
