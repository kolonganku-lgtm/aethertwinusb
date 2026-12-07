###### Class androidx.fragment.app.c (androidx.fragment.app.c)
.class public Landroidx/fragment/app/c;
.super Landroidx/fragment/app/x0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/c$d;,
        Landroidx/fragment/app/c$b;,
        Landroidx/fragment/app/c$c;
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;)V
    .registers 2

    .line 1
    invoke-direct {p0, p1}, Landroidx/fragment/app/x0;-><init>(Landroid/view/ViewGroup;)V

    return-void
.end method


# virtual methods
.method public b(Ljava/util/List;Z)V
    .registers 42
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/x0$d;",
            ">;Z)V"
        }
    .end annotation

    move-object/from16 v7, p0

    move/from16 v6, p2

    .line 1
    sget-object v8, Landroidx/fragment/app/x0$d$c;->f:Landroidx/fragment/app/x0$d$c;

    sget-object v9, Landroidx/fragment/app/x0$d$c;->e:Landroidx/fragment/app/x0$d$c;

    .line 2
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v10, v1

    move-object v11, v2

    :cond_10
    :goto_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_40

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/x0$d;

    .line 3
    iget-object v4, v1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 4
    iget-object v4, v4, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-static {v4}, Landroidx/fragment/app/x0$d$c;->c(Landroid/view/View;)Landroidx/fragment/app/x0$d$c;

    move-result-object v4

    .line 5
    iget-object v5, v1, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    .line 6
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    if-eqz v5, :cond_3a

    if-eq v5, v3, :cond_36

    if-eq v5, v2, :cond_3a

    const/4 v2, 0x3

    if-eq v5, v2, :cond_3a

    goto :goto_10

    :cond_36
    if-eq v4, v9, :cond_10

    move-object v11, v1

    goto :goto_10

    :cond_3a
    if-ne v4, v9, :cond_10

    if-nez v10, :cond_10

    move-object v10, v1

    goto :goto_10

    .line 7
    :cond_40
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 8
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 9
    new-instance v14, Ljava/util/ArrayList;

    move-object/from16 v0, p1

    invoke-direct {v14, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 10
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_55
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_a0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/x0$d;

    .line 11
    new-instance v2, Le0/a;

    invoke-direct {v2}, Le0/a;-><init>()V

    .line 12
    invoke-virtual {v1}, Landroidx/fragment/app/x0$d;->d()V

    .line 13
    iget-object v4, v1, Landroidx/fragment/app/x0$d;->e:Ljava/util/HashSet;

    invoke-virtual {v4, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 14
    new-instance v4, Landroidx/fragment/app/c$b;

    invoke-direct {v4, v1, v2, v6}, Landroidx/fragment/app/c$b;-><init>(Landroidx/fragment/app/x0$d;Le0/a;Z)V

    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    new-instance v2, Le0/a;

    invoke-direct {v2}, Le0/a;-><init>()V

    .line 16
    invoke-virtual {v1}, Landroidx/fragment/app/x0$d;->d()V

    .line 17
    iget-object v4, v1, Landroidx/fragment/app/x0$d;->e:Ljava/util/HashSet;

    invoke-virtual {v4, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 18
    new-instance v4, Landroidx/fragment/app/c$d;

    if-eqz v6, :cond_8a

    if-ne v1, v10, :cond_8e

    goto :goto_8c

    :cond_8a
    if-ne v1, v11, :cond_8e

    :goto_8c
    move v5, v3

    goto :goto_8f

    :cond_8e
    const/4 v5, 0x0

    .line 19
    :goto_8f
    invoke-direct {v4, v1, v2, v6, v5}, Landroidx/fragment/app/c$d;-><init>(Landroidx/fragment/app/x0$d;Le0/a;ZZ)V

    .line 20
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    new-instance v2, Landroidx/fragment/app/c$a;

    invoke-direct {v2, v7, v14, v1}, Landroidx/fragment/app/c$a;-><init>(Landroidx/fragment/app/c;Ljava/util/List;Landroidx/fragment/app/x0$d;)V

    .line 22
    iget-object v1, v1, Landroidx/fragment/app/x0$d;->d:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_55

    .line 23
    :cond_a0
    new-instance v15, Ljava/util/HashMap;

    invoke-direct {v15}, Ljava/util/HashMap;-><init>()V

    .line 24
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    move-object v5, v1

    :cond_ab
    :goto_ab
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_12b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/c$d;

    .line 25
    invoke-virtual {v1}, Landroidx/fragment/app/c$c;->b()Z

    move-result v2

    if-eqz v2, :cond_be

    goto :goto_ab

    .line 26
    :cond_be
    iget-object v2, v1, Landroidx/fragment/app/c$d;->c:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Landroidx/fragment/app/c$d;->c(Ljava/lang/Object;)Landroidx/fragment/app/s0;

    move-result-object v2

    .line 27
    iget-object v3, v1, Landroidx/fragment/app/c$d;->e:Ljava/lang/Object;

    .line 28
    invoke-virtual {v1, v3}, Landroidx/fragment/app/c$d;->c(Ljava/lang/Object;)Landroidx/fragment/app/s0;

    move-result-object v3

    const-string v4, " returned Transition "

    const-string v16, "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "

    if-eqz v2, :cond_fc

    if-eqz v3, :cond_fc

    if-ne v2, v3, :cond_d5

    goto :goto_fc

    .line 29
    :cond_d5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static/range {v16 .. v16}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 30
    iget-object v3, v1, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    .line 31
    iget-object v3, v3, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v1, Landroidx/fragment/app/c$d;->c:Ljava/lang/Object;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " which uses a different Transition  type than its shared element transition "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, Landroidx/fragment/app/c$d;->e:Ljava/lang/Object;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_fc
    :goto_fc
    if-eqz v2, :cond_ff

    goto :goto_100

    :cond_ff
    move-object v2, v3

    :goto_100
    if-nez v5, :cond_104

    move-object v5, v2

    goto :goto_ab

    :cond_104
    if-eqz v2, :cond_ab

    if-ne v5, v2, :cond_109

    goto :goto_ab

    .line 33
    :cond_109
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static/range {v16 .. v16}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 34
    iget-object v3, v1, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    .line 35
    iget-object v3, v3, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    iget-object v1, v1, Landroidx/fragment/app/c$d;->c:Ljava/lang/Object;

    .line 38
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " which uses a different Transition  type than other Fragments."

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_12b
    const-string v4, "FragmentManager"

    if-nez v5, :cond_156

    .line 39
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_133
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_14a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/c$d;

    .line 40
    iget-object v2, v1, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    .line 41
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v15, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    invoke-virtual {v1}, Landroidx/fragment/app/c$c;->a()V

    goto :goto_133

    :cond_14a
    const/4 v0, 0x0

    const/4 v1, 0x1

    move v9, v1

    move-object v10, v4

    move-object v13, v8

    move-object/from16 v24, v12

    move-object/from16 v29, v14

    move-object v8, v15

    goto/16 :goto_567

    .line 43
    :cond_156
    new-instance v3, Landroid/view/View;

    .line 44
    iget-object v0, v7, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    .line 45
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {v3, v0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 46
    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 47
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 48
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v24, v12

    .line 49
    new-instance v12, Lo/a;

    invoke-direct {v12}, Lo/a;-><init>()V

    .line 50
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v25

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object/from16 p1, v2

    move-object/from16 v2, v16

    move-object/from16 v26, v17

    move/from16 v27, v18

    move-object/from16 v16, v3

    move-object/from16 v17, v4

    move-object v3, v10

    move-object v4, v11

    :goto_18f
    invoke-interface/range {v25 .. v25}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_384

    invoke-interface/range {v25 .. v25}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v28, v9

    move-object/from16 v9, v18

    check-cast v9, Landroidx/fragment/app/c$d;

    .line 51
    iget-object v9, v9, Landroidx/fragment/app/c$d;->e:Ljava/lang/Object;

    if-eqz v9, :cond_1a6

    const/16 v18, 0x1

    goto :goto_1a8

    :cond_1a6
    const/16 v18, 0x0

    :goto_1a8
    if-eqz v18, :cond_35a

    if-eqz v3, :cond_35a

    if-eqz v4, :cond_35a

    .line 52
    invoke-virtual {v5, v9}, Landroidx/fragment/app/s0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 53
    invoke-virtual {v5, v2}, Landroidx/fragment/app/s0;->y(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    .line 54
    iget-object v2, v4, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 55
    iget-object v2, v2, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-eqz v2, :cond_1c0

    iget-object v2, v2, Landroidx/fragment/app/n$b;->i:Ljava/util/ArrayList;

    if-nez v2, :cond_1c5

    .line 56
    :cond_1c0
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    :cond_1c5
    move-object/from16 v18, v5

    .line 57
    iget-object v5, v3, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 58
    iget-object v5, v5, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-eqz v5, :cond_1d1

    iget-object v5, v5, Landroidx/fragment/app/n$b;->i:Ljava/util/ArrayList;

    if-nez v5, :cond_1d6

    .line 59
    :cond_1d1
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    :cond_1d6
    move-object/from16 v29, v14

    .line 60
    iget-object v14, v3, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 61
    iget-object v14, v14, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-eqz v14, :cond_1e2

    iget-object v14, v14, Landroidx/fragment/app/n$b;->j:Ljava/util/ArrayList;

    if-nez v14, :cond_1e7

    .line 62
    :cond_1e2
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    :cond_1e7
    const/16 v19, 0x0

    move-object/from16 v30, v8

    move-object/from16 v31, v13

    move/from16 v8, v19

    .line 63
    :goto_1ef
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    move-result v13

    if-ge v8, v13, :cond_20e

    .line 64
    invoke-virtual {v14, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    invoke-virtual {v2, v13}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v13

    move-object/from16 v19, v14

    const/4 v14, -0x1

    if-eq v13, v14, :cond_209

    .line 65
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    invoke-virtual {v2, v13, v14}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_209
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v14, v19

    goto :goto_1ef

    .line 66
    :cond_20e
    iget-object v5, v4, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 67
    iget-object v5, v5, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-eqz v5, :cond_218

    iget-object v5, v5, Landroidx/fragment/app/n$b;->j:Ljava/util/ArrayList;

    if-nez v5, :cond_21d

    .line 68
    :cond_218
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    :cond_21d
    move-object v8, v5

    if-nez v6, :cond_22b

    .line 69
    iget-object v5, v3, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 70
    invoke-virtual {v5}, Landroidx/fragment/app/n;->s()V

    .line 71
    iget-object v5, v4, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 72
    invoke-virtual {v5}, Landroidx/fragment/app/n;->p()V

    goto :goto_235

    .line 73
    :cond_22b
    iget-object v5, v3, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 74
    invoke-virtual {v5}, Landroidx/fragment/app/n;->p()V

    .line 75
    iget-object v5, v4, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 76
    invoke-virtual {v5}, Landroidx/fragment/app/n;->s()V

    .line 77
    :goto_235
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v13, 0x0

    :goto_23a
    if-ge v13, v5, :cond_254

    .line 78
    invoke-virtual {v2, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    .line 79
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v19

    move/from16 v20, v5

    move-object/from16 v5, v19

    check-cast v5, Ljava/lang/String;

    .line 80
    invoke-virtual {v12, v14, v5}, Lo/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v13, v13, 0x1

    move/from16 v5, v20

    goto :goto_23a

    .line 81
    :cond_254
    new-instance v13, Lo/a;

    invoke-direct {v13}, Lo/a;-><init>()V

    .line 82
    iget-object v5, v3, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 83
    iget-object v5, v5, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-virtual {v7, v13, v5}, Landroidx/fragment/app/c;->k(Ljava/util/Map;Landroid/view/View;)V

    .line 84
    invoke-static {v13, v2}, Lo/g;->k(Ljava/util/Map;Ljava/util/Collection;)Z

    .line 85
    invoke-virtual {v13}, Lo/a;->keySet()Ljava/util/Set;

    move-result-object v5

    .line 86
    invoke-static {v12, v5}, Lo/g;->k(Ljava/util/Map;Ljava/util/Collection;)Z

    .line 87
    new-instance v14, Lo/a;

    invoke-direct {v14}, Lo/a;-><init>()V

    .line 88
    iget-object v5, v4, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 89
    iget-object v5, v5, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-virtual {v7, v14, v5}, Landroidx/fragment/app/c;->k(Ljava/util/Map;Landroid/view/View;)V

    .line 90
    invoke-static {v14, v8}, Lo/g;->k(Ljava/util/Map;Ljava/util/Collection;)Z

    .line 91
    invoke-virtual {v12}, Lo/a;->values()Ljava/util/Collection;

    move-result-object v5

    .line 92
    invoke-static {v14, v5}, Lo/g;->k(Ljava/util/Map;Ljava/util/Collection;)Z

    .line 93
    invoke-static {v12, v14}, Landroidx/fragment/app/q0;->m(Lo/a;Lo/a;)V

    .line 94
    invoke-virtual {v12}, Lo/a;->keySet()Ljava/util/Set;

    move-result-object v5

    invoke-virtual {v7, v13, v5}, Landroidx/fragment/app/c;->l(Lo/a;Ljava/util/Collection;)V

    .line 95
    invoke-virtual {v12}, Lo/a;->values()Ljava/util/Collection;

    move-result-object v5

    invoke-virtual {v7, v14, v5}, Landroidx/fragment/app/c;->l(Lo/a;Ljava/util/Collection;)V

    .line 96
    invoke-virtual {v12}, Lo/h;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_2ad

    .line 97
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 98
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    const/4 v2, 0x0

    move-object/from16 v5, p1

    move-object v6, v0

    move-object/from16 v32, v12

    move-object v8, v15

    move-object/from16 v0, v16

    move-object/from16 v36, v17

    move-object/from16 v15, v18

    move-object v12, v1

    goto/16 :goto_36c

    .line 99
    :cond_2ad
    iget-object v4, v4, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    iget-object v3, v3, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    const/4 v5, 0x1

    .line 100
    invoke-static {v4, v3, v6, v13, v5}, Landroidx/fragment/app/q0;->c(Landroidx/fragment/app/n;Landroidx/fragment/app/n;ZLo/a;Z)V

    .line 101
    iget-object v4, v7, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    .line 102
    new-instance v3, Landroidx/fragment/app/h;

    move-object v6, v0

    move-object v0, v3

    move-object/from16 v32, v12

    move-object v12, v1

    move-object/from16 v1, p0

    move-object/from16 v33, v15

    move-object/from16 v15, p1

    move-object/from16 p1, v2

    move-object v2, v11

    move-object/from16 v34, v11

    move-object/from16 v35, v16

    move-object v11, v3

    move-object v3, v10

    move-object/from16 v37, v10

    move-object/from16 v36, v17

    move-object v10, v4

    move/from16 v4, p2

    move/from16 v16, v5

    move-object/from16 v38, v15

    move-object/from16 v15, v18

    move-object v5, v14

    invoke-direct/range {v0 .. v5}, Landroidx/fragment/app/h;-><init>(Landroidx/fragment/app/c;Landroidx/fragment/app/x0$d;Landroidx/fragment/app/x0$d;ZLo/a;)V

    invoke-static {v10, v11}, Li0/n;->a(Landroid/view/View;Ljava/lang/Runnable;)Li0/n;

    .line 103
    invoke-virtual {v13}, Lo/a;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 104
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_303

    const/4 v0, 0x0

    move-object/from16 v2, p1

    .line 105
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 106
    invoke-virtual {v13, v1}, Lo/h;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    .line 107
    invoke-virtual {v15, v9, v1}, Landroidx/fragment/app/s0;->t(Ljava/lang/Object;Landroid/view/View;)V

    move-object/from16 v26, v1

    goto :goto_304

    :cond_303
    const/4 v0, 0x0

    .line 108
    :goto_304
    invoke-virtual {v14}, Lo/a;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 109
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_32e

    .line 110
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 111
    invoke-virtual {v14, v0}, Lo/h;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_32e

    .line 112
    iget-object v1, v7, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    .line 113
    new-instance v2, Landroidx/fragment/app/i;

    move-object/from16 v5, v38

    invoke-direct {v2, v7, v15, v0, v5}, Landroidx/fragment/app/i;-><init>(Landroidx/fragment/app/c;Landroidx/fragment/app/s0;Landroid/view/View;Landroid/graphics/Rect;)V

    invoke-static {v1, v2}, Li0/n;->a(Landroid/view/View;Ljava/lang/Runnable;)Li0/n;

    move/from16 v27, v16

    goto :goto_330

    :cond_32e
    move-object/from16 v5, v38

    :goto_330
    move-object/from16 v0, v35

    .line 114
    invoke-virtual {v15, v9, v0, v12}, Landroidx/fragment/app/s0;->w(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v16, v15

    move-object/from16 v17, v9

    move-object/from16 v22, v9

    move-object/from16 v23, v6

    .line 115
    invoke-virtual/range {v16 .. v23}, Landroidx/fragment/app/s0;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V

    .line 116
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v8, v33

    move-object/from16 v10, v37

    invoke-virtual {v8, v10, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v11, v34

    .line 117
    invoke-virtual {v8, v11, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v2, v9

    move-object v3, v10

    move-object v4, v11

    goto :goto_36c

    :cond_35a
    move-object v6, v0

    move-object/from16 v30, v8

    move-object/from16 v32, v12

    move-object/from16 v31, v13

    move-object/from16 v29, v14

    move-object v8, v15

    move-object/from16 v0, v16

    move-object/from16 v36, v17

    move-object v12, v1

    move-object v15, v5

    move-object/from16 v5, p1

    :goto_36c
    move-object/from16 v16, v0

    move-object/from16 p1, v5

    move-object v0, v6

    move-object v1, v12

    move-object v5, v15

    move-object/from16 v9, v28

    move-object/from16 v14, v29

    move-object/from16 v13, v31

    move-object/from16 v12, v32

    move-object/from16 v17, v36

    move/from16 v6, p2

    move-object v15, v8

    move-object/from16 v8, v30

    goto/16 :goto_18f

    :cond_384
    move-object v6, v0

    move-object/from16 v30, v8

    move-object/from16 v28, v9

    move-object/from16 v32, v12

    move-object/from16 v31, v13

    move-object/from16 v29, v14

    move-object v8, v15

    move-object/from16 v0, v16

    move-object/from16 v36, v17

    move-object v12, v1

    move-object v15, v5

    move-object/from16 v5, p1

    .line 118
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 119
    invoke-virtual/range {v31 .. v31}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v10

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_3a3
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_4b0

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v1, v16

    check-cast v1, Landroidx/fragment/app/c$d;

    .line 120
    invoke-virtual {v1}, Landroidx/fragment/app/c$c;->b()Z

    move-result v16

    if-eqz v16, :cond_3d3

    move-object/from16 p2, v10

    .line 121
    iget-object v10, v1, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    move-object/from16 v34, v11

    .line 122
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v8, v10, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    invoke-virtual {v1}, Landroidx/fragment/app/c$c;->a()V

    move-object/from16 v35, v0

    move-object/from16 v25, v2

    move-object v1, v4

    move-object v2, v13

    move-object/from16 v0, v26

    move-object/from16 v4, v28

    move-object/from16 v13, v30

    goto/16 :goto_49e

    :cond_3d3
    move-object/from16 p2, v10

    move-object/from16 v34, v11

    .line 124
    iget-object v10, v1, Landroidx/fragment/app/c$d;->c:Ljava/lang/Object;

    .line 125
    invoke-virtual {v15, v10}, Landroidx/fragment/app/s0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    .line 126
    iget-object v11, v1, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    if-eqz v2, :cond_3e7

    if-eq v11, v3, :cond_3e5

    if-ne v11, v4, :cond_3e7

    :cond_3e5
    const/4 v4, 0x1

    goto :goto_3e8

    :cond_3e7
    const/4 v4, 0x0

    :goto_3e8
    if-nez v10, :cond_401

    if-nez v4, :cond_3f4

    .line 127
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v8, v11, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    invoke-virtual {v1}, Landroidx/fragment/app/c$c;->a()V

    :cond_3f4
    move-object/from16 v35, v0

    move-object/from16 v25, v2

    move-object v1, v13

    move-object/from16 v0, v26

    move-object/from16 v4, v28

    move-object/from16 v13, v30

    goto/16 :goto_49b

    :cond_401
    move-object/from16 v25, v2

    .line 129
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v33, v13

    .line 130
    iget-object v13, v11, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 131
    iget-object v13, v13, Landroidx/fragment/app/n;->H:Landroid/view/View;

    .line 132
    invoke-virtual {v7, v2, v13}, Landroidx/fragment/app/c;->j(Ljava/util/ArrayList;Landroid/view/View;)V

    if-eqz v4, :cond_41c

    if-ne v11, v3, :cond_419

    .line 133
    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    goto :goto_41c

    .line 134
    :cond_419
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 135
    :cond_41c
    :goto_41c
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_42a

    .line 136
    invoke-virtual {v15, v10, v0}, Landroidx/fragment/app/s0;->a(Ljava/lang/Object;Landroid/view/View;)V

    move-object/from16 v35, v0

    move-object/from16 v13, v30

    goto :goto_46d

    .line 137
    :cond_42a
    invoke-virtual {v15, v10, v2}, Landroidx/fragment/app/s0;->b(Ljava/lang/Object;Ljava/util/ArrayList;)V

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object/from16 v16, v15

    move-object/from16 v17, v10

    move-object/from16 v18, v10

    move-object/from16 v19, v2

    .line 138
    invoke-virtual/range {v16 .. v23}, Landroidx/fragment/app/s0;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V

    .line 139
    iget-object v4, v11, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    move-object/from16 v13, v30

    if-ne v4, v13, :cond_46b

    move-object/from16 v4, v29

    .line 140
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move-object/from16 v35, v0

    .line 141
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 142
    iget-object v4, v11, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 143
    iget-object v4, v4, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 144
    iget-object v4, v11, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 145
    iget-object v4, v4, Landroidx/fragment/app/n;->H:Landroid/view/View;

    .line 146
    invoke-virtual {v15, v10, v4, v0}, Landroidx/fragment/app/s0;->q(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V

    .line 147
    iget-object v0, v7, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    .line 148
    new-instance v4, Landroidx/fragment/app/j;

    invoke-direct {v4, v7, v2}, Landroidx/fragment/app/j;-><init>(Landroidx/fragment/app/c;Ljava/util/ArrayList;)V

    invoke-static {v0, v4}, Li0/n;->a(Landroid/view/View;Ljava/lang/Runnable;)Li0/n;

    goto :goto_46d

    :cond_46b
    move-object/from16 v35, v0

    .line 149
    :goto_46d
    iget-object v0, v11, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    move-object/from16 v4, v28

    if-ne v0, v4, :cond_47e

    .line 150
    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    if-eqz v27, :cond_47b

    .line 151
    invoke-virtual {v15, v10, v5}, Landroidx/fragment/app/s0;->s(Ljava/lang/Object;Landroid/graphics/Rect;)V

    :cond_47b
    move-object/from16 v0, v26

    goto :goto_483

    :cond_47e
    move-object/from16 v0, v26

    .line 152
    invoke-virtual {v15, v10, v0}, Landroidx/fragment/app/s0;->t(Ljava/lang/Object;Landroid/view/View;)V

    .line 153
    :goto_483
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v8, v11, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    iget-boolean v1, v1, Landroidx/fragment/app/c$d;->d:Z

    if-eqz v1, :cond_494

    const/4 v1, 0x0

    .line 155
    invoke-virtual {v15, v14, v10, v1}, Landroidx/fragment/app/s0;->m(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v1, v33

    goto :goto_49b

    :cond_494
    const/4 v1, 0x0

    move-object/from16 v2, v33

    .line 156
    invoke-virtual {v15, v2, v10, v1}, Landroidx/fragment/app/s0;->m(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    :goto_49b
    move-object v2, v1

    move-object/from16 v1, v34

    :goto_49e
    move-object/from16 v10, p2

    move-object/from16 v26, v0

    move-object/from16 v28, v4

    move-object/from16 v30, v13

    move-object/from16 v11, v34

    move-object/from16 v0, v35

    move-object v4, v1

    move-object v13, v2

    move-object/from16 v2, v25

    goto/16 :goto_3a3

    :cond_4b0
    move-object v1, v2

    move-object/from16 v34, v11

    move-object v2, v13

    move-object/from16 v13, v30

    .line 157
    invoke-virtual {v15, v14, v2, v1}, Landroidx/fragment/app/s0;->l(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 158
    invoke-virtual/range {v31 .. v31}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4be
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_535

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/fragment/app/c$d;

    .line 159
    invoke-virtual {v4}, Landroidx/fragment/app/c$c;->b()Z

    move-result v5

    if-eqz v5, :cond_4d1

    goto :goto_4be

    .line 160
    :cond_4d1
    iget-object v5, v4, Landroidx/fragment/app/c$d;->c:Ljava/lang/Object;

    .line 161
    iget-object v10, v4, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    move-object/from16 v11, v34

    if-eqz v1, :cond_4df

    if-eq v10, v3, :cond_4dd

    if-ne v10, v11, :cond_4df

    :cond_4dd
    const/4 v14, 0x1

    goto :goto_4e0

    :cond_4df
    const/4 v14, 0x0

    :goto_4e0
    if-nez v5, :cond_4e8

    if-eqz v14, :cond_4e5

    goto :goto_4e8

    :cond_4e5
    move-object/from16 v10, v36

    goto :goto_51b

    .line 162
    :cond_4e8
    :goto_4e8
    iget-object v5, v7, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    .line 163
    sget-object v14, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 164
    invoke-virtual {v5}, Landroid/view/View;->isLaidOut()Z

    move-result v5

    if-nez v5, :cond_51e

    const/4 v5, 0x2

    .line 165
    invoke-static {v5}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v5

    if-eqz v5, :cond_516

    const-string v5, "SpecialEffectsController: Container "

    .line 166
    invoke-static {v5}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    .line 167
    iget-object v14, v7, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    .line 168
    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v14, " has not been laid out. Completing operation "

    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v10, v36

    .line 169
    invoke-static {v10, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_518

    :cond_516
    move-object/from16 v10, v36

    .line 170
    :goto_518
    invoke-virtual {v4}, Landroidx/fragment/app/c$c;->a()V

    :goto_51b
    move-object/from16 v36, v10

    goto :goto_532

    :cond_51e
    move-object/from16 v10, v36

    .line 171
    iget-object v5, v4, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    .line 172
    iget-object v5, v5, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 173
    iget-object v14, v4, Landroidx/fragment/app/c$c;->b:Le0/a;

    move-object/from16 p2, v2

    .line 174
    new-instance v2, Landroidx/fragment/app/k;

    invoke-direct {v2, v7, v4}, Landroidx/fragment/app/k;-><init>(Landroidx/fragment/app/c;Landroidx/fragment/app/c$d;)V

    .line 175
    invoke-virtual {v15, v5, v0, v14, v2}, Landroidx/fragment/app/s0;->u(Landroidx/fragment/app/n;Ljava/lang/Object;Le0/a;Ljava/lang/Runnable;)V

    move-object/from16 v2, p2

    :goto_532
    move-object/from16 v34, v11

    goto :goto_4be

    :cond_535
    move-object/from16 v10, v36

    .line 176
    iget-object v2, v7, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    .line 177
    sget-object v3, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 178
    invoke-virtual {v2}, Landroid/view/View;->isLaidOut()Z

    move-result v2

    if-nez v2, :cond_543

    const/4 v0, 0x0

    goto :goto_566

    :cond_543
    const/4 v2, 0x4

    .line 179
    invoke-static {v9, v2}, Landroidx/fragment/app/q0;->o(Ljava/util/ArrayList;I)V

    .line 180
    invoke-virtual {v15, v6}, Landroidx/fragment/app/s0;->n(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    move-result-object v20

    .line 181
    iget-object v2, v7, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    .line 182
    invoke-virtual {v15, v2, v0}, Landroidx/fragment/app/s0;->c(Landroid/view/ViewGroup;Ljava/lang/Object;)V

    .line 183
    iget-object v0, v7, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    move-object/from16 v16, v15

    move-object/from16 v17, v0

    move-object/from16 v18, v12

    move-object/from16 v19, v6

    move-object/from16 v21, v32

    .line 184
    invoke-virtual/range {v16 .. v21}, Landroidx/fragment/app/s0;->v(Landroid/view/View;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/Map;)V

    const/4 v0, 0x0

    .line 185
    invoke-static {v9, v0}, Landroidx/fragment/app/q0;->o(Ljava/util/ArrayList;I)V

    .line 186
    invoke-virtual {v15, v1, v12, v6}, Landroidx/fragment/app/s0;->x(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    :goto_566
    const/4 v9, 0x1

    .line 187
    :goto_567
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v8, v1}, Ljava/util/HashMap;->containsValue(Ljava/lang/Object;)Z

    move-result v11

    .line 188
    iget-object v12, v7, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    .line 189
    invoke-virtual {v12}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v14

    .line 190
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 191
    invoke-virtual/range {v24 .. v24}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v16

    move v1, v0

    :goto_57d
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_633

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Landroidx/fragment/app/c$b;

    .line 192
    invoke-virtual {v6}, Landroidx/fragment/app/c$c;->b()Z

    move-result v2

    if-eqz v2, :cond_596

    .line 193
    invoke-virtual {v6}, Landroidx/fragment/app/c$c;->a()V

    :goto_593
    move/from16 p1, v0

    goto :goto_5dd

    .line 194
    :cond_596
    invoke-virtual {v6, v14}, Landroidx/fragment/app/c$b;->c(Landroid/content/Context;)Landroidx/fragment/app/u$a;

    move-result-object v2

    if-nez v2, :cond_5a0

    .line 195
    invoke-virtual {v6}, Landroidx/fragment/app/c$c;->a()V

    goto :goto_593

    .line 196
    :cond_5a0
    iget-object v5, v2, Landroidx/fragment/app/u$a;->b:Landroid/animation/Animator;

    if-nez v5, :cond_5a8

    .line 197
    invoke-virtual {v15, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_593

    .line 198
    :cond_5a8
    iget-object v4, v6, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    .line 199
    iget-object v2, v4, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 200
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move/from16 p1, v0

    invoke-virtual {v8, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5e0

    const/4 v0, 0x2

    .line 201
    invoke-static {v0}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_5da

    .line 202
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Ignoring Animator set on "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " as this Fragment was involved in a Transition."

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v10, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 203
    :cond_5da
    invoke-virtual {v6}, Landroidx/fragment/app/c$c;->a()V

    :goto_5dd
    move/from16 v0, p1

    goto :goto_57d

    .line 204
    :cond_5e0
    iget-object v0, v4, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    if-ne v0, v13, :cond_5e7

    move/from16 v17, v9

    goto :goto_5e9

    :cond_5e7
    move/from16 v17, p1

    :goto_5e9
    move-object/from16 v3, v29

    if-eqz v17, :cond_5f0

    .line 205
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 206
    :cond_5f0
    iget-object v2, v2, Landroidx/fragment/app/n;->H:Landroid/view/View;

    .line 207
    invoke-virtual {v12, v2}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    .line 208
    new-instance v1, Landroidx/fragment/app/d;

    move-object v0, v1

    move-object/from16 v33, v8

    move-object v8, v1

    move-object/from16 v1, p0

    move-object/from16 p1, v2

    move-object v2, v12

    move-object/from16 v18, v3

    move-object/from16 v3, p1

    move-object/from16 v19, v4

    move/from16 v4, v17

    move/from16 p2, v9

    move-object v9, v5

    move-object/from16 v5, v19

    move-object/from16 v17, v6

    invoke-direct/range {v0 .. v6}, Landroidx/fragment/app/d;-><init>(Landroidx/fragment/app/c;Landroid/view/ViewGroup;Landroid/view/View;ZLandroidx/fragment/app/x0$d;Landroidx/fragment/app/c$b;)V

    invoke-virtual {v9, v8}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    move-object/from16 v0, p1

    .line 209
    invoke-virtual {v9, v0}, Landroid/animation/Animator;->setTarget(Ljava/lang/Object;)V

    .line 210
    invoke-virtual {v9}, Landroid/animation/Animator;->start()V

    move-object/from16 v2, v17

    .line 211
    iget-object v0, v2, Landroidx/fragment/app/c$c;->b:Le0/a;

    .line 212
    new-instance v1, Landroidx/fragment/app/e;

    invoke-direct {v1, v7, v9}, Landroidx/fragment/app/e;-><init>(Landroidx/fragment/app/c;Landroid/animation/Animator;)V

    invoke-virtual {v0, v1}, Le0/a;->b(Le0/a$a;)V

    const/4 v0, 0x0

    move/from16 v1, p2

    move v9, v1

    move-object/from16 v29, v18

    move-object/from16 v8, v33

    goto/16 :goto_57d

    :cond_633
    move-object/from16 v18, v29

    .line 213
    invoke-virtual {v15}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_639
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6cd

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/c$b;

    .line 214
    iget-object v3, v2, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    .line 215
    iget-object v4, v3, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    const-string v5, "Ignoring Animation set on "

    if-eqz v11, :cond_66f

    const/4 v3, 0x2

    .line 216
    invoke-static {v3}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v3

    if-eqz v3, :cond_66b

    .line 217
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " as Animations cannot run alongside Transitions."

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v10, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 218
    :cond_66b
    invoke-virtual {v2}, Landroidx/fragment/app/c$c;->a()V

    goto :goto_639

    :cond_66f
    if-eqz v1, :cond_693

    const/4 v3, 0x2

    .line 219
    invoke-static {v3}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v3

    if-eqz v3, :cond_68f

    .line 220
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " as Animations cannot run alongside Animators."

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v10, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 221
    :cond_68f
    invoke-virtual {v2}, Landroidx/fragment/app/c$c;->a()V

    goto :goto_639

    .line 222
    :cond_693
    iget-object v4, v4, Landroidx/fragment/app/n;->H:Landroid/view/View;

    .line 223
    invoke-virtual {v2, v14}, Landroidx/fragment/app/c$b;->c(Landroid/content/Context;)Landroidx/fragment/app/u$a;

    move-result-object v5

    .line 224
    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    iget-object v5, v5, Landroidx/fragment/app/u$a;->a:Landroid/view/animation/Animation;

    .line 226
    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    iget-object v3, v3, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    .line 228
    sget-object v6, Landroidx/fragment/app/x0$d$c;->d:Landroidx/fragment/app/x0$d$c;

    if-eq v3, v6, :cond_6ae

    .line 229
    invoke-virtual {v4, v5}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 230
    invoke-virtual {v2}, Landroidx/fragment/app/c$c;->a()V

    goto :goto_6c1

    .line 231
    :cond_6ae
    invoke-virtual {v12, v4}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    .line 232
    new-instance v3, Landroidx/fragment/app/u$b;

    invoke-direct {v3, v5, v12, v4}, Landroidx/fragment/app/u$b;-><init>(Landroid/view/animation/Animation;Landroid/view/ViewGroup;Landroid/view/View;)V

    .line 233
    new-instance v5, Landroidx/fragment/app/f;

    invoke-direct {v5, v7, v12, v4, v2}, Landroidx/fragment/app/f;-><init>(Landroidx/fragment/app/c;Landroid/view/ViewGroup;Landroid/view/View;Landroidx/fragment/app/c$b;)V

    invoke-virtual {v3, v5}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 234
    invoke-virtual {v4, v3}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 235
    :goto_6c1
    iget-object v3, v2, Landroidx/fragment/app/c$c;->b:Le0/a;

    .line 236
    new-instance v5, Landroidx/fragment/app/g;

    invoke-direct {v5, v7, v4, v12, v2}, Landroidx/fragment/app/g;-><init>(Landroidx/fragment/app/c;Landroid/view/View;Landroid/view/ViewGroup;Landroidx/fragment/app/c$b;)V

    invoke-virtual {v3, v5}, Le0/a;->b(Le0/a$a;)V

    goto/16 :goto_639

    .line 237
    :cond_6cd
    invoke-virtual/range {v18 .. v18}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6d1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6e7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/x0$d;

    .line 238
    iget-object v2, v1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 239
    iget-object v2, v2, Landroidx/fragment/app/n;->H:Landroid/view/View;

    .line 240
    iget-object v1, v1, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    .line 241
    invoke-virtual {v1, v2}, Landroidx/fragment/app/x0$d$c;->a(Landroid/view/View;)V

    goto :goto_6d1

    .line 242
    :cond_6e7
    invoke-virtual/range {v18 .. v18}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method public j(Ljava/util/ArrayList;Landroid/view/View;)V
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Landroid/view/ViewGroup;

    if-eqz v0, :cond_2e

    .line 2
    move-object v0, p2

    check-cast v0, Landroid/view/ViewGroup;

    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->isTransitionGroup()Z

    move-result v1

    if-eqz v1, :cond_17

    .line 4
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_37

    .line 5
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_37

    .line 6
    :cond_17
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p2

    const/4 v1, 0x0

    :goto_1c
    if-ge v1, p2, :cond_37

    .line 7
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 8
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    move-result v3

    if-nez v3, :cond_2b

    .line 9
    invoke-virtual {p0, p1, v2}, Landroidx/fragment/app/c;->j(Ljava/util/ArrayList;Landroid/view/View;)V

    :cond_2b
    add-int/lit8 v1, v1, 0x1

    goto :goto_1c

    .line 10
    :cond_2e
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_37

    .line 11
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_37
    :goto_37
    return-void
.end method

.method public k(Ljava/util/Map;Landroid/view/View;)V
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/view/View;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 2
    invoke-virtual {p2}, Landroid/view/View;->getTransitionName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_b

    .line 3
    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    :cond_b
    instance-of v0, p2, Landroid/view/ViewGroup;

    if-eqz v0, :cond_28

    .line 5
    check-cast p2, Landroid/view/ViewGroup;

    .line 6
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_16
    if-ge v1, v0, :cond_28

    .line 7
    invoke-virtual {p2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 8
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    move-result v3

    if-nez v3, :cond_25

    .line 9
    invoke-virtual {p0, p1, v2}, Landroidx/fragment/app/c;->k(Ljava/util/Map;Landroid/view/View;)V

    :cond_25
    add-int/lit8 v1, v1, 0x1

    goto :goto_16

    :cond_28
    return-void
.end method

.method public l(Lo/a;Ljava/util/Collection;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo/a<",
            "Ljava/lang/String;",
            "Landroid/view/View;",
            ">;",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lo/a;->entrySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Lo/g$b;

    invoke-virtual {p1}, Lo/g$b;->iterator()Ljava/util/Iterator;

    move-result-object p1

    .line 2
    :cond_a
    :goto_a
    move-object v0, p1

    check-cast v0, Lo/g$d;

    invoke-virtual {v0}, Lo/g$d;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2f

    .line 3
    invoke-virtual {v0}, Lo/g$d;->next()Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/util/Map$Entry;

    .line 4
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    sget-object v2, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getTransitionName()Ljava/lang/String;

    move-result-object v1

    .line 6
    invoke-interface {p2, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    .line 7
    invoke-virtual {v0}, Lo/g$d;->remove()V

    goto :goto_a

    :cond_2f
    return-void
.end method

###### Class androidx.fragment.app.c.a (androidx.fragment.app.c$a)
.class public Landroidx/fragment/app/c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/c;->b(Ljava/util/List;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Landroidx/fragment/app/x0$d;

.field public final synthetic f:Landroidx/fragment/app/c;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/c;Ljava/util/List;Landroidx/fragment/app/x0$d;)V
    .registers 4

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/c$a;->f:Landroidx/fragment/app/c;

    iput-object p2, p0, Landroidx/fragment/app/c$a;->d:Ljava/util/List;

    iput-object p3, p0, Landroidx/fragment/app/c$a;->e:Landroidx/fragment/app/x0$d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/c$a;->d:Ljava/util/List;

    iget-object v1, p0, Landroidx/fragment/app/c$a;->e:Landroidx/fragment/app/x0$d;

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_21

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/c$a;->d:Ljava/util/List;

    iget-object v1, p0, Landroidx/fragment/app/c$a;->e:Landroidx/fragment/app/x0$d;

    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/c$a;->f:Landroidx/fragment/app/c;

    iget-object v1, p0, Landroidx/fragment/app/c$a;->e:Landroidx/fragment/app/x0$d;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object v0, v1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 5
    iget-object v0, v0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    .line 6
    iget-object v1, v1, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    .line 7
    invoke-virtual {v1, v0}, Landroidx/fragment/app/x0$d$c;->a(Landroid/view/View;)V

    :cond_21
    return-void
.end method

###### Class androidx.fragment.app.c.b (androidx.fragment.app.c$b)
.class public Landroidx/fragment/app/c$b;
.super Landroidx/fragment/app/c$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public c:Z

.field public d:Z

.field public e:Landroidx/fragment/app/u$a;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x0$d;Le0/a;Z)V
    .registers 4

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/fragment/app/c$c;-><init>(Landroidx/fragment/app/x0$d;Le0/a;)V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Landroidx/fragment/app/c$b;->d:Z

    .line 3
    iput-boolean p3, p0, Landroidx/fragment/app/c$b;->c:Z

    return-void
.end method


# virtual methods
.method public c(Landroid/content/Context;)Landroidx/fragment/app/u$a;
    .registers 6

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/c$b;->d:Z

    if-eqz v0, :cond_7

    .line 2
    iget-object p1, p0, Landroidx/fragment/app/c$b;->e:Landroidx/fragment/app/u$a;

    return-object p1

    .line 3
    :cond_7
    iget-object v0, p0, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    .line 4
    iget-object v1, v0, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 5
    iget-object v0, v0, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    .line 6
    sget-object v2, Landroidx/fragment/app/x0$d$c;->e:Landroidx/fragment/app/x0$d$c;

    const/4 v3, 0x1

    if-ne v0, v2, :cond_14

    move v0, v3

    goto :goto_15

    :cond_14
    const/4 v0, 0x0

    :goto_15
    iget-boolean v2, p0, Landroidx/fragment/app/c$b;->c:Z

    .line 7
    invoke-static {p1, v1, v0, v2}, Landroidx/fragment/app/u;->a(Landroid/content/Context;Landroidx/fragment/app/n;ZZ)Landroidx/fragment/app/u$a;

    move-result-object p1

    iput-object p1, p0, Landroidx/fragment/app/c$b;->e:Landroidx/fragment/app/u$a;

    .line 8
    iput-boolean v3, p0, Landroidx/fragment/app/c$b;->d:Z

    return-object p1
.end method

###### Class androidx.fragment.app.c.C0013c (androidx.fragment.app.c$c)
.class public Landroidx/fragment/app/c$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final a:Landroidx/fragment/app/x0$d;

.field public final b:Le0/a;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x0$d;Le0/a;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    .line 3
    iput-object p2, p0, Landroidx/fragment/app/c$c;->b:Le0/a;

    return-void
.end method


# virtual methods
.method public a()V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    iget-object v1, p0, Landroidx/fragment/app/c$c;->b:Le0/a;

    .line 2
    iget-object v2, v0, Landroidx/fragment/app/x0$d;->e:Ljava/util/HashSet;

    invoke-virtual {v2, v1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_17

    iget-object v1, v0, Landroidx/fragment/app/x0$d;->e:Ljava/util/HashSet;

    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_17

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/x0$d;->b()V

    :cond_17
    return-void
.end method

.method public b()Z
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 3
    iget-object v0, v0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    .line 4
    invoke-static {v0}, Landroidx/fragment/app/x0$d$c;->c(Landroid/view/View;)Landroidx/fragment/app/x0$d$c;

    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    .line 6
    iget-object v1, v1, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    if-eq v0, v1, :cond_19

    .line 7
    sget-object v2, Landroidx/fragment/app/x0$d$c;->e:Landroidx/fragment/app/x0$d$c;

    if-eq v0, v2, :cond_17

    if-eq v1, v2, :cond_17

    goto :goto_19

    :cond_17
    const/4 v0, 0x0

    goto :goto_1a

    :cond_19
    :goto_19
    const/4 v0, 0x1

    :goto_1a
    return v0
.end method

###### Class androidx.fragment.app.c.d (androidx.fragment.app.c$d)
.class public Landroidx/fragment/app/c$d;
.super Landroidx/fragment/app/c$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final c:Ljava/lang/Object;

.field public final d:Z

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x0$d;Le0/a;ZZ)V
    .registers 8

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/fragment/app/c$c;-><init>(Landroidx/fragment/app/x0$d;Le0/a;)V

    .line 2
    iget-object p2, p1, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    .line 3
    sget-object v0, Landroidx/fragment/app/x0$d$c;->e:Landroidx/fragment/app/x0$d$c;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne p2, v0, :cond_2a

    if-eqz p3, :cond_14

    .line 4
    iget-object p2, p1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 5
    invoke-virtual {p2}, Landroidx/fragment/app/n;->y()Ljava/lang/Object;

    move-result-object p2

    goto :goto_1a

    .line 6
    :cond_14
    iget-object p2, p1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 7
    invoke-virtual {p2}, Landroidx/fragment/app/n;->o()Ljava/lang/Object;

    move-object p2, v2

    :goto_1a
    iput-object p2, p0, Landroidx/fragment/app/c$d;->c:Ljava/lang/Object;

    if-eqz p3, :cond_23

    .line 8
    iget-object p2, p1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 9
    iget-object p2, p2, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    goto :goto_27

    .line 10
    :cond_23
    iget-object p2, p1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 11
    iget-object p2, p2, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    .line 12
    :goto_27
    iput-boolean v1, p0, Landroidx/fragment/app/c$d;->d:Z

    goto :goto_3d

    :cond_2a
    if-eqz p3, :cond_33

    .line 13
    iget-object p2, p1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 14
    invoke-virtual {p2}, Landroidx/fragment/app/n;->A()Ljava/lang/Object;

    move-result-object p2

    goto :goto_39

    .line 15
    :cond_33
    iget-object p2, p1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 16
    invoke-virtual {p2}, Landroidx/fragment/app/n;->r()Ljava/lang/Object;

    move-object p2, v2

    :goto_39
    iput-object p2, p0, Landroidx/fragment/app/c$d;->c:Ljava/lang/Object;

    .line 17
    iput-boolean v1, p0, Landroidx/fragment/app/c$d;->d:Z

    :goto_3d
    if-eqz p4, :cond_52

    if-eqz p3, :cond_4a

    .line 18
    iget-object p1, p1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 19
    invoke-virtual {p1}, Landroidx/fragment/app/n;->C()Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Landroidx/fragment/app/c$d;->e:Ljava/lang/Object;

    goto :goto_54

    .line 20
    :cond_4a
    iget-object p1, p1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 21
    invoke-virtual {p1}, Landroidx/fragment/app/n;->B()Ljava/lang/Object;

    iput-object v2, p0, Landroidx/fragment/app/c$d;->e:Ljava/lang/Object;

    goto :goto_54

    .line 22
    :cond_52
    iput-object v2, p0, Landroidx/fragment/app/c$d;->e:Ljava/lang/Object;

    :goto_54
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Landroidx/fragment/app/s0;
    .registers 5

    if-nez p1, :cond_4

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_4
    sget-object v0, Landroidx/fragment/app/q0;->b:Landroidx/fragment/app/s0;

    .line 2
    instance-of v1, p1, Landroid/transition/Transition;

    if-eqz v1, :cond_b

    return-object v0

    .line 3
    :cond_b
    sget-object v0, Landroidx/fragment/app/q0;->c:Landroidx/fragment/app/s0;

    if-eqz v0, :cond_16

    .line 4
    invoke-virtual {v0, p1}, Landroidx/fragment/app/s0;->e(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_16

    return-object v0

    .line 5
    :cond_16
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Transition "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " for fragment "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    iget-object p1, p0, Landroidx/fragment/app/c$c;->a:Landroidx/fragment/app/x0$d;

    .line 7
    iget-object p1, p1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 8
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not a valid framework Transition or AndroidX Transition"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
