package r;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {
    /* JADX WARN: Code duplicated, block: B:125:0x01eb A[PHI: r23 r24
      0x01eb: PHI (r23v3 boolean) = (r23v1 boolean), (r23v7 boolean) binds: [B:124:0x01e9, B:115:0x01d3] A[DONT_GENERATE, DONT_INLINE]
      0x01eb: PHI (r24v3 boolean) = (r24v1 boolean), (r24v6 boolean) binds: [B:124:0x01e9, B:115:0x01d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:126:0x01ed A[PHI: r23 r24
      0x01ed: PHI (r23v5 boolean) = (r23v1 boolean), (r23v7 boolean) binds: [B:124:0x01e9, B:115:0x01d3] A[DONT_GENERATE, DONT_INLINE]
      0x01ed: PHI (r24v5 boolean) = (r24v1 boolean), (r24v6 boolean) binds: [B:124:0x01e9, B:115:0x01d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:179:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:199:0x0316  */
    /* JADX WARN: Code duplicated, block: B:201:0x0319  */
    /* JADX WARN: Code duplicated, block: B:203:0x031f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0340  */
    /* JADX WARN: Code duplicated, block: B:71:0x0139  */
    public static void a(f fVar, p.d dVar, ArrayList<e> arrayList, int i3) {
        int i4;
        c[] cVarArr;
        int i5;
        boolean z3;
        boolean z4;
        int i6;
        boolean z5;
        boolean z6;
        int i7;
        c[] cVarArr2;
        e eVar;
        e eVar2;
        int i8;
        p.d dVar2;
        int i9;
        e eVar3;
        d dVar3;
        p.h hVar;
        p.h hVar2;
        int i10;
        d dVar4;
        p.h hVar3;
        int i11;
        int size;
        float f4;
        boolean z7;
        d dVar5;
        e eVar4;
        int i12;
        int i13;
        e eVar5;
        int iL;
        f fVar2 = fVar;
        p.d dVar6 = dVar;
        int i14 = 2;
        if (i3 == 0) {
            i4 = fVar2.f4692z0;
            cVarArr = fVar2.C0;
            i5 = 0;
        } else {
            i4 = fVar2.A0;
            cVarArr = fVar2.B0;
            i5 = 2;
        }
        int i15 = 0;
        while (i15 < i4) {
            c cVar = cVarArr[i15];
            int i16 = 8;
            int i17 = 1;
            if (cVar.f4623t) {
                z3 = true;
            } else {
                int i18 = cVar.f4618o * i14;
                e eVar6 = cVar.f4604a;
                e eVar7 = eVar6;
                boolean z8 = false;
                while (!z8) {
                    cVar.f4612i += i17;
                    e[] eVarArr = eVar6.f4669n0;
                    int i19 = cVar.f4618o;
                    eVarArr[i19] = null;
                    eVar6.f4667m0[i19] = null;
                    if (eVar6.f4657h0 != i16) {
                        cVar.f4615l += i17;
                        if (eVar6.k(i19) != 3) {
                            int i20 = cVar.f4616m;
                            int i21 = cVar.f4618o;
                            if (i21 == 0) {
                                iL = eVar6.r();
                            } else {
                                iL = i21 == i17 ? eVar6.l() : 0;
                            }
                            cVar.f4616m = i20 + iL;
                        }
                        int iD = eVar6.Q[i18].d() + cVar.f4616m;
                        cVar.f4616m = iD;
                        int i22 = i18 + 1;
                        cVar.f4616m = eVar6.Q[i22].d() + iD;
                        int iD2 = eVar6.Q[i18].d() + cVar.f4617n;
                        cVar.f4617n = iD2;
                        cVar.f4617n = eVar6.Q[i22].d() + iD2;
                        if (cVar.f4605b == null) {
                            cVar.f4605b = eVar6;
                        }
                        cVar.f4607d = eVar6;
                        int[] iArr = eVar6.T;
                        int i23 = cVar.f4618o;
                        if (iArr[i23] == 3) {
                            int[] iArr2 = eVar6.f4676s;
                            if (iArr2[i23] == 0 || iArr2[i23] == 3 || iArr2[i23] == i14) {
                                cVar.f4613j++;
                                float[] fArr = eVar6.f4665l0;
                                float f5 = fArr[i23];
                                if (f5 > 0.0f) {
                                    cVar.f4614k += fArr[i23];
                                }
                                if (eVar6.f4657h0 != 8 && iArr[i23] == 3 && (iArr2[i23] == 0 || iArr2[i23] == 3)) {
                                    if (f5 < 0.0f) {
                                        cVar.f4620q = true;
                                    } else {
                                        cVar.f4621r = true;
                                    }
                                    if (cVar.f4611h == null) {
                                        cVar.f4611h = new ArrayList<>();
                                    }
                                    cVar.f4611h.add(eVar6);
                                }
                                if (cVar.f4609f == null) {
                                    cVar.f4609f = eVar6;
                                }
                                e eVar8 = cVar.f4610g;
                                if (eVar8 != null) {
                                    eVar8.f4667m0[cVar.f4618o] = eVar6;
                                }
                                cVar.f4610g = eVar6;
                            }
                        }
                    }
                    if (eVar7 != eVar6) {
                        eVar7.f4669n0[cVar.f4618o] = eVar6;
                    }
                    d dVar7 = eVar6.Q[i18 + 1].f4629f;
                    if (dVar7 != null) {
                        eVar5 = dVar7.f4627d;
                        d[] dVarArr = eVar5.Q;
                        if (dVarArr[i18].f4629f == null || dVarArr[i18].f4629f.f4627d != eVar6) {
                            eVar5 = null;
                        }
                    } else {
                        eVar5 = null;
                    }
                    if (eVar5 == null) {
                        eVar5 = eVar6;
                        z8 = true;
                    }
                    eVar7 = eVar6;
                    i17 = 1;
                    i16 = 8;
                    i14 = 2;
                    eVar6 = eVar5;
                }
                e eVar9 = cVar.f4605b;
                if (eVar9 != null) {
                    cVar.f4616m -= eVar9.Q[i18].d();
                }
                e eVar10 = cVar.f4607d;
                if (eVar10 != null) {
                    cVar.f4616m -= eVar10.Q[i18 + 1].d();
                }
                cVar.f4606c = eVar6;
                if (cVar.f4618o == 0 && cVar.f4619p) {
                    cVar.f4608e = eVar6;
                } else {
                    cVar.f4608e = cVar.f4604a;
                }
                cVar.f4622s = cVar.f4621r && cVar.f4620q;
                z3 = true;
            }
            cVar.f4623t = z3;
            if (arrayList == null || arrayList.contains(cVar.f4604a)) {
                e eVar11 = cVar.f4604a;
                e eVar12 = cVar.f4606c;
                e eVar13 = cVar.f4605b;
                e eVar14 = cVar.f4607d;
                e eVar15 = cVar.f4608e;
                float f6 = cVar.f4614k;
                boolean z9 = fVar2.T[i3] == 2;
                if (i3 == 0) {
                    int i24 = eVar15.f4661j0;
                    boolean z10 = i24 == 0;
                    if (i24 == 1) {
                        z5 = true;
                        i13 = 2;
                    } else {
                        i13 = 2;
                        z5 = false;
                    }
                    z4 = z10;
                    if (i24 == i13) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } else {
                    int i25 = eVar15.f4663k0;
                    z4 = i25 == 0;
                    if (i25 == 1) {
                        i6 = 2;
                        z5 = true;
                    } else {
                        i6 = 2;
                        z5 = false;
                    }
                    if (i25 == i6) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
                e eVar16 = eVar11;
                boolean z11 = false;
                while (!z11) {
                    d dVar8 = eVar16.Q[i5];
                    int i26 = z6 ? 1 : 4;
                    int iD3 = dVar8.d();
                    int i27 = i15;
                    boolean z12 = eVar16.T[i3] == 3 && eVar16.f4676s[i3] == 0;
                    d dVar9 = dVar8.f4629f;
                    if (dVar9 != null && eVar16 != eVar11) {
                        iD3 = dVar9.d() + iD3;
                    }
                    int i28 = iD3;
                    if (z6 && eVar16 != eVar11 && eVar16 != eVar13) {
                        i26 = 8;
                    }
                    d dVar10 = dVar8.f4629f;
                    if (dVar10 != null) {
                        if (eVar16 == eVar13) {
                            dVar6.f(dVar8.f4632i, dVar10.f4632i, i28, 6);
                        } else {
                            dVar6.f(dVar8.f4632i, dVar10.f4632i, i28, 8);
                        }
                        if (z12 && !z6) {
                            i26 = 5;
                        }
                        dVar6.d(dVar8.f4632i, dVar8.f4629f.f4632i, i28, (eVar16 == eVar13 && z6 && eVar16.S[i3]) ? 5 : i26);
                    } else {
                        eVar15 = eVar15;
                        cVarArr = cVarArr;
                    }
                    if (z9) {
                        if (eVar16.f4657h0 == 8 || eVar16.T[i3] != 3) {
                            i12 = 0;
                        } else {
                            d[] dVarArr2 = eVar16.Q;
                            i12 = 0;
                            dVar6.f(dVarArr2[i5 + 1].f4632i, dVarArr2[i5].f4632i, 0, 5);
                        }
                        dVar6.f(eVar16.Q[i5].f4632i, fVar2.Q[i5].f4632i, i12, 8);
                    }
                    d dVar11 = eVar16.Q[i5 + 1].f4629f;
                    if (dVar11 != null) {
                        eVar4 = dVar11.f4627d;
                        d[] dVarArr3 = eVar4.Q;
                        if (dVarArr3[i5].f4629f == null || dVarArr3[i5].f4629f.f4627d != eVar16) {
                            eVar4 = null;
                        }
                    } else {
                        eVar4 = null;
                    }
                    if (eVar4 != null) {
                        eVar16 = eVar4;
                    } else {
                        z11 = true;
                    }
                    i4 = i4;
                    i15 = i27;
                    cVarArr = cVarArr;
                    eVar15 = eVar15;
                }
                e eVar17 = eVar15;
                int i29 = i15;
                i7 = i4;
                cVarArr2 = cVarArr;
                if (eVar14 != null) {
                    int i30 = i5 + 1;
                    if (eVar12.Q[i30].f4629f != null) {
                        d dVar12 = eVar14.Q[i30];
                        if ((eVar14.T[i3] == 3 && eVar14.f4676s[i3] == 0) && !z6) {
                            d dVar13 = dVar12.f4629f;
                            if (dVar13.f4627d == fVar2) {
                                dVar6.d(dVar12.f4632i, dVar13.f4632i, -dVar12.d(), 5);
                            } else if (z6) {
                                dVar5 = dVar12.f4629f;
                                if (dVar5.f4627d == fVar2) {
                                    dVar6.d(dVar12.f4632i, dVar5.f4632i, -dVar12.d(), 4);
                                }
                            }
                        } else if (z6) {
                            dVar5 = dVar12.f4629f;
                            if (dVar5.f4627d == fVar2) {
                                dVar6.d(dVar12.f4632i, dVar5.f4632i, -dVar12.d(), 4);
                            }
                        }
                        dVar6.g(dVar12.f4632i, eVar12.Q[i30].f4629f.f4632i, -dVar12.d(), 6);
                    }
                }
                if (z9) {
                    int i31 = i5 + 1;
                    p.h hVar4 = fVar2.Q[i31].f4632i;
                    d[] dVarArr4 = eVar12.Q;
                    dVar6.f(hVar4, dVarArr4[i31].f4632i, dVarArr4[i31].d(), 8);
                }
                ArrayList<e> arrayList2 = cVar.f4611h;
                if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                    float f7 = (!cVar.f4620q || cVar.f4622s) ? f6 : cVar.f4613j;
                    e eVar18 = null;
                    float f8 = 0.0f;
                    int i32 = 0;
                    while (i32 < size) {
                        e eVar19 = arrayList2.get(i32);
                        float f9 = eVar19.f4665l0[i3];
                        if (f9 < 0.0f) {
                            if (cVar.f4622s) {
                                d[] dVarArr5 = eVar19.Q;
                                arrayList2 = arrayList2;
                                dVar6.d(dVarArr5[i5 + 1].f4632i, dVarArr5[i5].f4632i, 0, 4);
                                z7 = false;
                            } else {
                                f4 = 0.0f;
                                f9 = 1.0f;
                            }
                            cVar = cVar;
                            size = size;
                            f7 = f7;
                            i32++;
                            arrayList2 = arrayList2;
                            f7 = f7;
                            size = size;
                            cVar = cVar;
                        } else {
                            f4 = 0.0f;
                        }
                        if (f9 == f4) {
                            d[] dVarArr6 = eVar19.Q;
                            z7 = false;
                            dVar6.d(dVarArr6[i5 + 1].f4632i, dVarArr6[i5].f4632i, 0, 8);
                            cVar = cVar;
                            size = size;
                            f7 = f7;
                        } else {
                            if (eVar18 != null) {
                                d[] dVarArr7 = eVar18.Q;
                                p.h hVar5 = dVarArr7[i5].f4632i;
                                int i33 = i5 + 1;
                                p.h hVar6 = dVarArr7[i33].f4632i;
                                d[] dVarArr8 = eVar19.Q;
                                p.h hVar7 = dVarArr8[i5].f4632i;
                                p.h hVar8 = dVarArr8[i33].f4632i;
                                p.b bVarM = dVar.m();
                                bVarM.f4532b = 0.0f;
                                if (f7 == 0.0f || f8 == f9) {
                                    bVarM.f4534d.d(hVar5, 1.0f);
                                    bVarM.f4534d.d(hVar6, -1.0f);
                                    bVarM.f4534d.d(hVar8, 1.0f);
                                    bVarM.f4534d.d(hVar7, -1.0f);
                                } else if (f8 == 0.0f) {
                                    bVarM.f4534d.d(hVar5, 1.0f);
                                    bVarM.f4534d.d(hVar6, -1.0f);
                                } else if (f9 == f4) {
                                    bVarM.f4534d.d(hVar7, 1.0f);
                                    bVarM.f4534d.d(hVar8, -1.0f);
                                } else {
                                    float f10 = (f8 / f7) / (f9 / f7);
                                    bVarM.f4534d.d(hVar5, 1.0f);
                                    bVarM.f4534d.d(hVar6, -1.0f);
                                    bVarM.f4534d.d(hVar8, f10);
                                    bVarM.f4534d.d(hVar7, -f10);
                                }
                                dVar6.c(bVarM);
                            } else {
                                f7 = f7;
                            }
                            f8 = f9;
                            eVar18 = eVar19;
                        }
                        i32++;
                        arrayList2 = arrayList2;
                        f7 = f7;
                        size = size;
                        cVar = cVar;
                    }
                }
                c cVar2 = cVar;
                if (eVar13 == null || !(eVar13 == eVar14 || z6)) {
                    eVar = eVar14;
                    eVar2 = eVar13;
                    i8 = i29;
                    if (z4 && eVar2 != null) {
                        int i34 = cVar2.f4613j;
                        boolean z13 = i34 > 0 && cVar2.f4612i == i34;
                        e eVar20 = eVar2;
                        e eVar21 = eVar20;
                        while (eVar21 != null) {
                            e eVar22 = eVar21.f4669n0[i3];
                            while (true) {
                                if (eVar22 == null) {
                                    i10 = 8;
                                    break;
                                }
                                i10 = 8;
                                if (eVar22.f4657h0 != 8) {
                                    break;
                                } else {
                                    eVar22 = eVar22.f4669n0[i3];
                                }
                            }
                            if (eVar22 != null || eVar21 == eVar) {
                                d dVar14 = eVar21.Q[i5];
                                p.h hVar9 = dVar14.f4632i;
                                d dVar15 = dVar14.f4629f;
                                p.h hVar10 = dVar15 != null ? dVar15.f4632i : null;
                                if (eVar20 != eVar21) {
                                    hVar10 = eVar20.Q[i5 + 1].f4632i;
                                } else if (eVar21 == eVar2) {
                                    d[] dVarArr9 = eVar11.Q;
                                    hVar10 = dVarArr9[i5].f4629f != null ? dVarArr9[i5].f4629f.f4632i : null;
                                }
                                int iD4 = dVar14.d();
                                int i35 = i5 + 1;
                                int iD5 = eVar21.Q[i35].d();
                                if (eVar22 != null) {
                                    dVar4 = eVar22.Q[i5];
                                    hVar3 = dVar4.f4632i;
                                } else {
                                    dVar4 = eVar12.Q[i35].f4629f;
                                    hVar3 = dVar4 != null ? dVar4.f4632i : null;
                                }
                                p.h hVar11 = eVar21.Q[i35].f4632i;
                                if (dVar4 != null) {
                                    iD5 += dVar4.d();
                                }
                                int iD6 = eVar20.Q[i35].d() + iD4;
                                if (hVar9 == null || hVar10 == null || hVar3 == null || hVar11 == null) {
                                    i11 = 8;
                                } else {
                                    if (eVar21 == eVar2) {
                                        iD6 = eVar2.Q[i5].d();
                                    }
                                    i11 = 8;
                                    dVar.b(hVar9, hVar10, iD6, 0.5f, hVar3, hVar11, eVar21 == eVar ? eVar.Q[i35].d() : iD5, z13 ? 8 : 5);
                                }
                            } else {
                                i11 = i10;
                            }
                            eVar20 = eVar21.f4657h0 != i11 ? eVar21 : eVar20;
                            eVar21 = eVar22;
                        }
                    } else if (z5 && eVar2 != null) {
                        int i36 = cVar2.f4613j;
                        boolean z14 = i36 > 0 && cVar2.f4612i == i36;
                        e eVar23 = eVar2;
                        e eVar24 = eVar23;
                        while (eVar23 != null) {
                            e eVar25 = eVar23.f4669n0[i3];
                            while (eVar25 != null && eVar25.f4657h0 == 8) {
                                eVar25 = eVar25.f4669n0[i3];
                            }
                            if (eVar23 == eVar2 || eVar23 == eVar || eVar25 == null) {
                                eVar3 = eVar25;
                            } else {
                                e eVar26 = eVar25 == eVar ? null : eVar25;
                                d dVar16 = eVar23.Q[i5];
                                p.h hVar12 = dVar16.f4632i;
                                int i37 = i5 + 1;
                                p.h hVar13 = eVar24.Q[i37].f4632i;
                                int iD7 = dVar16.d();
                                int iD8 = eVar23.Q[i37].d();
                                if (eVar26 != null) {
                                    dVar3 = eVar26.Q[i5];
                                    hVar = dVar3.f4632i;
                                    d dVar17 = dVar3.f4629f;
                                    hVar2 = dVar17 != null ? dVar17.f4632i : null;
                                } else {
                                    dVar3 = eVar.Q[i5];
                                    hVar = dVar3 != null ? dVar3.f4632i : null;
                                    hVar2 = eVar23.Q[i37].f4632i;
                                }
                                int iD9 = dVar3 != null ? dVar3.d() + iD8 : iD8;
                                int iD10 = eVar24.Q[i37].d() + iD7;
                                int i38 = z14 ? 8 : 4;
                                if (hVar12 != null && hVar13 != null && hVar != null && hVar2 != null) {
                                    dVar.b(hVar12, hVar13, iD10, 0.5f, hVar, hVar2, iD9, i38);
                                }
                                eVar3 = eVar26;
                            }
                            if (eVar23.f4657h0 != 8) {
                                eVar24 = eVar23;
                            }
                            eVar23 = eVar3;
                        }
                        d dVar18 = eVar2.Q[i5];
                        d dVar19 = eVar11.Q[i5].f4629f;
                        int i39 = i5 + 1;
                        d dVar20 = eVar.Q[i39];
                        d dVar21 = eVar12.Q[i39].f4629f;
                        if (dVar19 == null) {
                            dVar2 = dVar;
                            i9 = 5;
                        } else if (eVar2 != eVar) {
                            dVar2 = dVar;
                            i9 = 5;
                            dVar2.d(dVar18.f4632i, dVar19.f4632i, dVar18.d(), 5);
                        } else {
                            dVar2 = dVar;
                            i9 = 5;
                            if (dVar21 != null) {
                                dVar.b(dVar18.f4632i, dVar19.f4632i, dVar18.d(), 0.5f, dVar20.f4632i, dVar21.f4632i, dVar20.d(), 5);
                            }
                        }
                        if (dVar21 != null && eVar2 != eVar) {
                            dVar2.d(dVar20.f4632i, dVar21.f4632i, -dVar20.d(), i9);
                        }
                    }
                    dVar2 = dVar;
                } else {
                    d dVar22 = eVar11.Q[i5];
                    int i40 = i5 + 1;
                    d dVar23 = eVar12.Q[i40];
                    d dVar24 = dVar22.f4629f;
                    p.h hVar14 = dVar24 != null ? dVar24.f4632i : null;
                    d dVar25 = dVar23.f4629f;
                    p.h hVar15 = dVar25 != null ? dVar25.f4632i : null;
                    d dVar26 = eVar13.Q[i5];
                    if (eVar14 != null) {
                        dVar23 = eVar14.Q[i40];
                    }
                    if (hVar14 == null || hVar15 == null) {
                        eVar = eVar14;
                        eVar2 = eVar13;
                        i8 = i29;
                        dVar2 = dVar6;
                    } else {
                        float f11 = i3 == 0 ? eVar17.f4651e0 : eVar17.f4653f0;
                        int iD11 = dVar26.d();
                        eVar = eVar14;
                        eVar2 = eVar13;
                        i8 = i29;
                        dVar.b(dVar26.f4632i, hVar14, iD11, f11, hVar15, dVar23.f4632i, dVar23.d(), 7);
                        dVar2 = dVar;
                    }
                }
                if ((z4 || z5) && eVar2 != null && eVar2 != eVar) {
                    d[] dVarArr10 = eVar2.Q;
                    d dVar27 = dVarArr10[i5];
                    e eVar27 = eVar == null ? eVar2 : eVar;
                    int i41 = i5 + 1;
                    d dVar28 = eVar27.Q[i41];
                    d dVar29 = dVar27.f4629f;
                    p.h hVar16 = dVar29 != null ? dVar29.f4632i : null;
                    d dVar30 = dVar28.f4629f;
                    p.h hVar17 = dVar30 != null ? dVar30.f4632i : null;
                    if (eVar12 != eVar27) {
                        d dVar31 = eVar12.Q[i41].f4629f;
                        hVar17 = dVar31 != null ? dVar31.f4632i : null;
                    }
                    if (eVar2 == eVar27) {
                        dVar27 = dVarArr10[i5];
                        dVar28 = dVarArr10[i41];
                    }
                    if (hVar16 != null && hVar17 != null) {
                        dVar.b(dVar27.f4632i, hVar16, dVar27.d(), 0.5f, hVar17, dVar28.f4632i, eVar27.Q[i41].d(), 5);
                    }
                }
            } else {
                i8 = i15;
                dVar2 = dVar6;
                i7 = i4;
                cVarArr2 = cVarArr;
            }
            i15 = i8 + 1;
            fVar2 = fVar;
            dVar6 = dVar2;
            i4 = i7;
            cVarArr = cVarArr2;
            i14 = 2;
        }
    }
}
