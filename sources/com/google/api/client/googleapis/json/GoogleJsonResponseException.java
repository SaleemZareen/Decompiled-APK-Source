package com.google.api.client.googleapis.json;

import b.d.b.a.c.c;
import b.d.b.a.c.f;
import b.d.b.a.c.i;
import b.d.b.a.d.b0;
import b.d.b.a.d.c0;
import b.d.b.a.d.x;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.http.o;
import com.google.api.client.http.s;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class GoogleJsonResponseException extends HttpResponseException {
    private static final long serialVersionUID = 409811126989994864L;

    public GoogleJsonResponseException(HttpResponseException.a aVar, a aVar2) {
        super(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab A[Catch: IOException -> 0x009a, TryCatch #0 {IOException -> 0x009a, blocks: (B:53:0x00ab, B:55:0x00b2, B:54:0x00af, B:44:0x0096, B:48:0x00a0), top: B:66:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00af A[Catch: IOException -> 0x009a, TryCatch #0 {IOException -> 0x009a, blocks: (B:53:0x00ab, B:55:0x00b2, B:54:0x00af, B:44:0x0096, B:48:0x00a0), top: B:66:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3 A[Catch: IOException -> 0x00b8, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00b8, blocks: (B:3:0x0015, B:5:0x001b, B:7:0x0027, B:56:0x00b3), top: B:67:0x0015 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.api.client.googleapis.json.a] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public static GoogleJsonResponseException b(c cVar, s sVar) throws Throwable {
        String strM;
        f fVarB;
        a aVar;
        HttpResponseException.a aVar2 = new HttpResponseException.a(sVar.g(), sVar.h(), sVar.e());
        x.d(cVar);
        ?? r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        try {
            if (sVar.k()) {
                strM = sVar.m();
            } else {
                String strD = sVar.d();
                if (o.c("application/json; charset=UTF-8", strD)) {
                    try {
                        if (sVar.b() != null) {
                            try {
                                fVarB = cVar.b(sVar.b());
                                try {
                                    i iVarF = fVarB.f();
                                    if (iVarF == null) {
                                        iVarF = fVarB.o();
                                    }
                                    if (iVarF != null) {
                                        fVarB.A("error");
                                        if (fVarB.f() == i.VALUE_STRING) {
                                            strM = fVarB.n();
                                        } else if (fVarB.f() == i.START_OBJECT) {
                                            a aVar3 = (a) fVarB.t(a.class);
                                            try {
                                                strM = aVar3.k();
                                                r1 = aVar3;
                                            } catch (IOException e2) {
                                                aVar = aVar3;
                                                e = e2;
                                                try {
                                                    e.printStackTrace();
                                                    if (fVarB == null) {
                                                        sVar.j();
                                                    } else if (aVar == null) {
                                                        fVarB.a();
                                                    }
                                                    strM = null;
                                                    r1 = aVar;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    if (fVarB != null) {
                                                        sVar.j();
                                                    } else if (aVar == null) {
                                                        fVarB.a();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                aVar = aVar3;
                                                th = th2;
                                                if (fVarB != null) {
                                                    sVar.j();
                                                } else if (aVar == null) {
                                                    fVarB.a();
                                                }
                                                throw th;
                                            }
                                        } else {
                                            strM = null;
                                        }
                                    } else {
                                        strM = null;
                                    }
                                    try {
                                        if (fVarB == null) {
                                            sVar.j();
                                        } else if (r1 == 0) {
                                            fVarB.a();
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                        r1 = r1;
                                        e.printStackTrace();
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    aVar = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    aVar = null;
                                }
                            } catch (IOException e5) {
                                e = e5;
                                fVarB = null;
                                aVar = null;
                            } catch (Throwable th4) {
                                th = th4;
                                fVarB = null;
                                aVar = null;
                            }
                        } else {
                            strM = sVar.m();
                        }
                    } catch (IOException e6) {
                        e = e6;
                        strM = null;
                        r1 = strD;
                    }
                } else {
                    strM = sVar.m();
                }
            }
        } catch (IOException e7) {
            e = e7;
            strM = null;
        }
        StringBuilder sbA = HttpResponseException.a(sVar);
        if (!c0.a(strM)) {
            sbA.append(b0.f2752a);
            sbA.append(strM);
            aVar2.a(strM);
        }
        aVar2.c(sbA.toString());
        return new GoogleJsonResponseException(aVar2, r1);
    }
}
