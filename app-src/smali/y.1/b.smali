.class public final Ly/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/A;
.implements LL/d0;
.implements LM/i;


# static fields
.field public static final I:Ljava/util/regex/Pattern;

.field public static final J:Ljava/util/regex/Pattern;


# instance fields
.field public A:[LM/j;

.field public B:[Ly/k;

.field public C:LL/m;

.field public D:Lz/c;

.field public E:I

.field public F:Ljava/util/List;

.field public G:Z

.field public H:J

.field public final j:I

.field public final k:LH/p;

.field public final l:Lt/z;

.field public final m:LA/j;

.field public final n:LB/k;

.field public final o:LL/T;

.field public final p:J

.field public final q:LP/q;

.field public final r:LP/e;

.field public final s:LL/k0;

.field public final t:[Ly/a;

.field public final u:LB/k;

.field public final v:Ly/n;

.field public final w:Ljava/util/IdentityHashMap;

.field public final x:LA/f;

.field public final y:LA/f;

.field public z:LL/z;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "CC([1-4])=(.+)"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ly/b;->I:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    const-string v0, "([1-4])=lang:(\\w+)(,.+)?"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Ly/b;->J:Ljava/util/regex/Pattern;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(ILz/c;LL/T;ILH/p;Lt/z;LA/j;LA/f;LB/k;LA/f;JLP/q;LP/e;LB/k;Ly/d;Lw/j;)V
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move/from16 v2, p4

    move-object/from16 v3, p5

    move-object/from16 v4, p7

    move-object/from16 v5, p14

    .line 1
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move/from16 v6, p1

    .line 2
    iput v6, v0, Ly/b;->j:I

    .line 3
    iput-object v1, v0, Ly/b;->D:Lz/c;

    move-object/from16 v6, p3

    .line 4
    iput-object v6, v0, Ly/b;->o:LL/T;

    .line 5
    iput v2, v0, Ly/b;->E:I

    .line 6
    iput-object v3, v0, Ly/b;->k:LH/p;

    move-object/from16 v6, p6

    .line 7
    iput-object v6, v0, Ly/b;->l:Lt/z;

    .line 8
    iput-object v4, v0, Ly/b;->m:LA/j;

    move-object/from16 v6, p8

    .line 9
    iput-object v6, v0, Ly/b;->y:LA/f;

    move-object/from16 v6, p9

    .line 10
    iput-object v6, v0, Ly/b;->n:LB/k;

    move-object/from16 v6, p10

    .line 11
    iput-object v6, v0, Ly/b;->x:LA/f;

    move-wide/from16 v6, p11

    .line 12
    iput-wide v6, v0, Ly/b;->p:J

    move-object/from16 v6, p13

    .line 13
    iput-object v6, v0, Ly/b;->q:LP/q;

    .line 14
    iput-object v5, v0, Ly/b;->r:LP/e;

    move-object/from16 v6, p15

    .line 15
    iput-object v6, v0, Ly/b;->u:LB/k;

    const/4 v7, 0x1

    .line 16
    iput-boolean v7, v0, Ly/b;->G:Z

    .line 17
    new-instance v8, Ly/n;

    move-object/from16 v9, p16

    invoke-direct {v8, v1, v9, v5}, Ly/n;-><init>(Lz/c;Ly/d;LP/e;)V

    iput-object v8, v0, Ly/b;->v:Ly/n;

    const/4 v5, 0x0

    .line 18
    new-array v8, v5, [LM/j;

    .line 19
    iput-object v8, v0, Ly/b;->A:[LM/j;

    .line 20
    new-array v8, v5, [Ly/k;

    iput-object v8, v0, Ly/b;->B:[Ly/k;

    .line 21
    new-instance v8, Ljava/util/IdentityHashMap;

    invoke-direct {v8}, Ljava/util/IdentityHashMap;-><init>()V

    iput-object v8, v0, Ly/b;->w:Ljava/util/IdentityHashMap;

    .line 22
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    new-instance v6, LL/m;

    sget-object v8, LS0/I;->k:LS0/G;

    .line 24
    sget-object v8, LS0/Z;->n:LS0/Z;

    .line 25
    invoke-direct {v6, v8, v8}, LL/m;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 26
    iput-object v6, v0, Ly/b;->C:LL/m;

    .line 27
    invoke-virtual {v1, v2}, Lz/c;->b(I)Lz/h;

    move-result-object v1

    .line 28
    iget-object v2, v1, Lz/h;->d:Ljava/util/List;

    iput-object v2, v0, Ly/b;->F:Ljava/util/List;

    .line 29
    iget-object v1, v1, Lz/h;->c:Ljava/util/List;

    .line 30
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v6

    .line 31
    new-instance v8, Ljava/util/HashMap;

    invoke-static {v6}, LS0/r;->a(I)I

    move-result v9

    invoke-direct {v8, v9}, Ljava/util/HashMap;-><init>(I)V

    .line 32
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    new-instance v10, Landroid/util/SparseArray;

    invoke-direct {v10, v6}, Landroid/util/SparseArray;-><init>(I)V

    move v11, v5

    :goto_0
    if-ge v11, v6, :cond_0

    .line 34
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lz/a;

    iget-wide v12, v12, Lz/a;->a:J

    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v8, v12, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 36
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    invoke-virtual {v10, v11, v12}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_0

    :cond_0
    move v11, v5

    :goto_1
    const/4 v12, -0x1

    if-ge v11, v6, :cond_6

    .line 39
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lz/a;

    .line 40
    iget-object v14, v13, Lz/a;->e:Ljava/util/List;

    iget-object v13, v13, Lz/a;->f:Ljava/util/List;

    .line 41
    const-string v15, "http://dashif.org/guidelines/trickmode"

    invoke-static {v14, v15}, Ly/b;->c(Ljava/util/List;Ljava/lang/String;)Lz/f;

    move-result-object v14

    if-nez v14, :cond_1

    .line 42
    invoke-static {v13, v15}, Ly/b;->c(Ljava/util/List;Ljava/lang/String;)Lz/f;

    move-result-object v14

    :cond_1
    if-eqz v14, :cond_2

    .line 43
    iget-object v14, v14, Lz/f;->b:Ljava/lang/String;

    invoke-static {v14}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v14

    .line 44
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v14

    invoke-virtual {v8, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Integer;

    if-eqz v14, :cond_2

    .line 45
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    goto :goto_2

    :cond_2
    move v14, v11

    :goto_2
    if-ne v14, v11, :cond_4

    .line 46
    const-string v15, "urn:mpeg:dash:adaptation-set-switching:2016"

    invoke-static {v13, v15}, Ly/b;->c(Ljava/util/List;Ljava/lang/String;)Lz/f;

    move-result-object v13

    if-eqz v13, :cond_4

    .line 47
    iget-object v13, v13, Lz/f;->b:Ljava/lang/String;

    sget v15, Lr/w;->a:I

    .line 48
    const-string v15, ","

    invoke-virtual {v13, v15, v12}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v12

    .line 49
    array-length v13, v12

    move v15, v5

    :goto_3
    if-ge v15, v13, :cond_4

    aget-object v16, v12, v15

    .line 50
    invoke-static/range {v16 .. v16}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v16

    move/from16 p1, v7

    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    invoke-virtual {v8, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    if-eqz v7, :cond_3

    .line 51
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    invoke-static {v14, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    move v14, v7

    :cond_3
    add-int/lit8 v15, v15, 0x1

    move/from16 v7, p1

    goto :goto_3

    :cond_4
    move/from16 p1, v7

    if-eq v14, v11, :cond_5

    .line 52
    invoke-virtual {v10, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/List;

    .line 53
    invoke-virtual {v10, v14}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    .line 54
    invoke-interface {v12, v7}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 55
    invoke-virtual {v10, v11, v12}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 56
    invoke-virtual {v9, v7}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_5
    add-int/lit8 v11, v11, 0x1

    move/from16 v7, p1

    goto/16 :goto_1

    :cond_6
    move/from16 p1, v7

    .line 57
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v6

    new-array v7, v6, [[I

    move v8, v5

    :goto_4
    if-ge v8, v6, :cond_7

    .line 58
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/Collection;

    invoke-static {v10}, La/a;->R(Ljava/util/Collection;)[I

    move-result-object v10

    aput-object v10, v7, v8

    .line 59
    invoke-static {v10}, Ljava/util/Arrays;->sort([I)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_4

    .line 60
    :cond_7
    new-array v8, v6, [Z

    .line 61
    new-array v9, v6, [[Lo/n;

    move v10, v5

    move v11, v10

    :goto_5
    if-ge v10, v6, :cond_10

    .line 62
    aget-object v13, v7, v10

    .line 63
    array-length v14, v13

    move v15, v5

    :goto_6
    if-ge v15, v14, :cond_a

    aget v12, v13, v15

    .line 64
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lz/a;

    iget-object v12, v12, Lz/a;->c:Ljava/util/List;

    move-object/from16 v16, v7

    .line 65
    :goto_7
    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v7

    if-ge v5, v7, :cond_9

    .line 66
    invoke-interface {v12, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lz/m;

    .line 67
    iget-object v7, v7, Lz/m;->m:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_8

    .line 68
    aput-boolean p1, v8, v10

    add-int/lit8 v11, v11, 0x1

    goto :goto_8

    :cond_8
    add-int/lit8 v5, v5, 0x1

    goto :goto_7

    :cond_9
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v7, v16

    const/4 v5, 0x0

    const/4 v12, -0x1

    goto :goto_6

    :cond_a
    move-object/from16 v16, v7

    .line 69
    :goto_8
    aget-object v5, v16, v10

    .line 70
    array-length v7, v5

    const/4 v12, 0x0

    :goto_9
    if-ge v12, v7, :cond_e

    aget v13, v5, v12

    .line 71
    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lz/a;

    .line 72
    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lz/a;

    iget-object v13, v13, Lz/a;->d:Ljava/util/List;

    move-object/from16 p4, v5

    const/4 v15, 0x0

    .line 73
    :goto_a
    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v5

    if-ge v15, v5, :cond_d

    .line 74
    invoke-interface {v13, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz/f;

    move/from16 v17, v7

    .line 75
    const-string v7, "urn:scte:dash:cc:cea-608:2015"

    move-object/from16 p6, v8

    iget-object v8, v5, Lz/f;->a:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_b

    .line 76
    new-instance v7, Lo/m;

    invoke-direct {v7}, Lo/m;-><init>()V

    const-string v8, "application/cea-608"

    .line 77
    invoke-static {v8}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iput-object v8, v7, Lo/m;->m:Ljava/lang/String;

    .line 78
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v12, v14, Lz/a;->a:J

    invoke-virtual {v8, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v12, ":cea608"

    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 79
    iput-object v8, v7, Lo/m;->a:Ljava/lang/String;

    .line 80
    new-instance v8, Lo/n;

    invoke-direct {v8, v7}, Lo/n;-><init>(Lo/m;)V

    .line 81
    sget-object v7, Ly/b;->I:Ljava/util/regex/Pattern;

    invoke-static {v5, v7, v8}, Ly/b;->k(Lz/f;Ljava/util/regex/Pattern;Lo/n;)[Lo/n;

    move-result-object v5

    goto :goto_b

    .line 82
    :cond_b
    const-string v7, "urn:scte:dash:cc:cea-708:2015"

    iget-object v8, v5, Lz/f;->a:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_c

    .line 83
    new-instance v7, Lo/m;

    invoke-direct {v7}, Lo/m;-><init>()V

    const-string v8, "application/cea-708"

    .line 84
    invoke-static {v8}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iput-object v8, v7, Lo/m;->m:Ljava/lang/String;

    .line 85
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v12, v14, Lz/a;->a:J

    invoke-virtual {v8, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v12, ":cea708"

    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 86
    iput-object v8, v7, Lo/m;->a:Ljava/lang/String;

    .line 87
    new-instance v8, Lo/n;

    invoke-direct {v8, v7}, Lo/n;-><init>(Lo/m;)V

    .line 88
    sget-object v7, Ly/b;->J:Ljava/util/regex/Pattern;

    invoke-static {v5, v7, v8}, Ly/b;->k(Lz/f;Ljava/util/regex/Pattern;Lo/n;)[Lo/n;

    move-result-object v5

    goto :goto_b

    :cond_c
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v8, p6

    move/from16 v7, v17

    goto/16 :goto_a

    :cond_d
    move/from16 v17, v7

    move-object/from16 p6, v8

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v5, p4

    goto/16 :goto_9

    :cond_e
    move-object/from16 p6, v8

    const/4 v5, 0x0

    .line 89
    new-array v7, v5, [Lo/n;

    move-object v5, v7

    .line 90
    :goto_b
    aput-object v5, v9, v10

    .line 91
    array-length v5, v5

    if-eqz v5, :cond_f

    add-int/lit8 v11, v11, 0x1

    :cond_f
    add-int/lit8 v10, v10, 0x1

    move-object/from16 v8, p6

    move-object/from16 v7, v16

    const/4 v5, 0x0

    const/4 v12, -0x1

    goto/16 :goto_5

    :cond_10
    move-object/from16 v16, v7

    move-object/from16 p6, v8

    add-int/2addr v11, v6

    .line 92
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v5

    add-int/2addr v5, v11

    .line 93
    new-array v7, v5, [Lo/P;

    .line 94
    new-array v5, v5, [Ly/a;

    const/4 v8, 0x0

    const/4 v10, 0x0

    .line 95
    :goto_c
    const-string v11, "application/x-emsg"

    if-ge v8, v6, :cond_18

    .line 96
    aget-object v12, v16, v8

    .line 97
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 98
    array-length v14, v12

    const/4 v15, 0x0

    :goto_d
    if-ge v15, v14, :cond_11

    move/from16 p1, v6

    aget v6, v12, v15

    .line 99
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lz/a;

    iget-object v6, v6, Lz/a;->c:Ljava/util/List;

    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    add-int/lit8 v15, v15, 0x1

    move/from16 v6, p1

    goto :goto_d

    :cond_11
    move/from16 p1, v6

    .line 100
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v6

    new-array v14, v6, [Lo/n;

    const/4 v15, 0x0

    :goto_e
    if-ge v15, v6, :cond_12

    .line 101
    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v17

    move/from16 p4, v6

    move-object/from16 v6, v17

    check-cast v6, Lz/m;

    iget-object v6, v6, Lz/m;->j:Lo/n;

    move-object/from16 v17, v9

    .line 102
    invoke-virtual {v6}, Lo/n;->a()Lo/m;

    move-result-object v9

    .line 103
    invoke-interface {v4, v6}, LA/j;->a(Lo/n;)I

    move-result v6

    .line 104
    iput v6, v9, Lo/m;->K:I

    .line 105
    new-instance v6, Lo/n;

    invoke-direct {v6, v9}, Lo/n;-><init>(Lo/m;)V

    .line 106
    aput-object v6, v14, v15

    add-int/lit8 v15, v15, 0x1

    move/from16 v6, p4

    move-object/from16 v9, v17

    goto :goto_e

    :cond_12
    move-object/from16 v17, v9

    const/4 v6, 0x0

    .line 107
    aget v9, v12, v6

    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lz/a;

    move/from16 p12, v10

    .line 108
    iget-wide v9, v6, Lz/a;->a:J

    const-wide/16 v18, -0x1

    cmp-long v13, v9, v18

    if-eqz v13, :cond_13

    .line 109
    invoke-static {v9, v10}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v9

    goto :goto_f

    .line 110
    :cond_13
    const-string v9, "unset:"

    .line 111
    invoke-static {v9, v8}, LB/z;->h(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v9

    :goto_f
    add-int/lit8 v10, p12, 0x1

    .line 112
    aget-boolean v13, p6, v8

    if-eqz v13, :cond_14

    add-int/lit8 v13, p12, 0x2

    goto :goto_10

    :cond_14
    move v13, v10

    const/4 v10, -0x1

    .line 113
    :goto_10
    aget-object v15, v17, v8

    array-length v15, v15

    if-eqz v15, :cond_15

    add-int/lit8 v15, v13, 0x1

    goto :goto_11

    :cond_15
    move v15, v13

    const/4 v13, -0x1

    .line 114
    :goto_11
    invoke-static {v3, v14}, Ly/b;->j(LH/p;[Lo/n;)V

    move-object/from16 v18, v1

    .line 115
    new-instance v1, Lo/P;

    invoke-direct {v1, v9, v14}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    aput-object v1, v7, p12

    .line 116
    iget v1, v6, Lz/a;->b:I

    .line 117
    new-instance v6, Ly/a;

    .line 118
    sget-object v14, LS0/I;->k:LS0/G;

    .line 119
    sget-object v14, LS0/Z;->n:LS0/Z;

    const/16 v19, 0x0

    const/16 v20, -0x1

    move/from16 p9, v1

    move-object/from16 p8, v6

    move/from16 p13, v10

    move-object/from16 p11, v12

    move/from16 p14, v13

    move-object/from16 p16, v14

    move/from16 p10, v19

    move/from16 p15, v20

    .line 120
    invoke-direct/range {p8 .. p16}, Ly/a;-><init>(II[IIIIILS0/I;)V

    move-object/from16 v12, p8

    move-object/from16 v6, p11

    move/from16 v1, p12

    .line 121
    aput-object v12, v5, v1

    const/4 v12, -0x1

    if-eq v10, v12, :cond_16

    .line 122
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 p12, v1

    const-string v1, ":emsg"

    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 123
    new-instance v12, Lo/m;

    invoke-direct {v12}, Lo/m;-><init>()V

    .line 124
    iput-object v1, v12, Lo/m;->a:Ljava/lang/String;

    .line 125
    invoke-static {v11}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    iput-object v11, v12, Lo/m;->m:Ljava/lang/String;

    .line 126
    new-instance v11, Lo/n;

    invoke-direct {v11, v12}, Lo/n;-><init>(Lo/m;)V

    .line 127
    new-instance v12, Lo/P;

    filled-new-array {v11}, [Lo/n;

    move-result-object v11

    invoke-direct {v12, v1, v11}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    aput-object v12, v7, v10

    .line 128
    new-instance v1, Ly/a;

    const/4 v11, -0x1

    const/4 v12, -0x1

    const/16 v19, 0x5

    const/16 v20, 0x1

    const/16 v21, -0x1

    move-object/from16 p8, v1

    move-object/from16 p11, v6

    move/from16 p14, v11

    move/from16 p15, v12

    move-object/from16 p16, v14

    move/from16 p9, v19

    move/from16 p10, v20

    move/from16 p13, v21

    .line 129
    invoke-direct/range {p8 .. p16}, Ly/a;-><init>(II[IIIIILS0/I;)V

    move-object/from16 v11, p8

    move/from16 v1, p12

    .line 130
    aput-object v11, v5, v10

    const/4 v12, -0x1

    :cond_16
    if-eq v13, v12, :cond_17

    .line 131
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, ":cc"

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 132
    aget-object v10, v17, v8

    .line 133
    invoke-static {v10}, LS0/I;->k([Ljava/lang/Object;)LS0/Z;

    move-result-object v10

    .line 134
    new-instance v11, Ly/a;

    const/4 v14, -0x1

    const/16 v19, -0x1

    const/16 v20, 0x3

    const/16 v21, 0x1

    const/16 v22, -0x1

    move/from16 p12, v1

    move-object/from16 p11, v6

    move-object/from16 p16, v10

    move-object/from16 p8, v11

    move/from16 p14, v14

    move/from16 p15, v19

    move/from16 p9, v20

    move/from16 p10, v21

    move/from16 p13, v22

    invoke-direct/range {p8 .. p16}, Ly/a;-><init>(II[IIIIILS0/I;)V

    move-object/from16 v1, p8

    .line 135
    aput-object v1, v5, v13

    .line 136
    aget-object v1, v17, v8

    invoke-static {v3, v1}, Ly/b;->j(LH/p;[Lo/n;)V

    .line 137
    new-instance v1, Lo/P;

    aget-object v6, v17, v8

    invoke-direct {v1, v9, v6}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    aput-object v1, v7, v13

    :cond_17
    add-int/lit8 v8, v8, 0x1

    move/from16 v6, p1

    move v10, v15

    move-object/from16 v9, v17

    move-object/from16 v1, v18

    goto/16 :goto_c

    :cond_18
    move v1, v10

    const/4 v1, 0x0

    .line 138
    :goto_12
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_19

    .line 139
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lz/g;

    .line 140
    new-instance v4, Lo/m;

    invoke-direct {v4}, Lo/m;-><init>()V

    .line 141
    invoke-virtual {v3}, Lz/g;->a()Ljava/lang/String;

    move-result-object v6

    .line 142
    iput-object v6, v4, Lo/m;->a:Ljava/lang/String;

    .line 143
    invoke-static {v11}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iput-object v6, v4, Lo/m;->m:Ljava/lang/String;

    .line 144
    new-instance v6, Lo/n;

    invoke-direct {v6, v4}, Lo/n;-><init>(Lo/m;)V

    .line 145
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3}, Lz/g;->a()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ":"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 146
    new-instance v4, Lo/P;

    filled-new-array {v6}, [Lo/n;

    move-result-object v6

    invoke-direct {v4, v3, v6}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    aput-object v4, v7, v10

    add-int/lit8 v3, v10, 0x1

    .line 147
    new-instance v4, Ly/a;

    const/4 v6, 0x0

    new-array v8, v6, [I

    .line 148
    sget-object v9, LS0/I;->k:LS0/G;

    .line 149
    sget-object v9, LS0/Z;->n:LS0/Z;

    const/4 v12, 0x5

    const/4 v13, 0x2

    const/4 v14, -0x1

    const/4 v15, -0x1

    const/16 v16, -0x1

    move/from16 p14, v1

    move-object/from16 p7, v4

    move-object/from16 p10, v8

    move-object/from16 p15, v9

    move/from16 p8, v12

    move/from16 p9, v13

    move/from16 p11, v14

    move/from16 p12, v15

    move/from16 p13, v16

    .line 150
    invoke-direct/range {p7 .. p15}, Ly/a;-><init>(II[IIIIILS0/I;)V

    .line 151
    aput-object v4, v5, v10

    add-int/lit8 v1, v1, 0x1

    move v10, v3

    goto :goto_12

    .line 152
    :cond_19
    new-instance v1, LL/k0;

    invoke-direct {v1, v7}, LL/k0;-><init>([Lo/P;)V

    invoke-static {v1, v5}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v1

    .line 153
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, LL/k0;

    iput-object v2, v0, Ly/b;->s:LL/k0;

    .line 154
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, [Ly/a;

    iput-object v1, v0, Ly/b;->t:[Ly/a;

    return-void
.end method

.method public static c(Ljava/util/List;Ljava/lang/String;)Lz/f;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 7
    .line 8
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lz/f;

    .line 13
    .line 14
    iget-object v2, v1, Lz/f;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method

.method public static j(LH/p;[Lo/n;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-ge v0, v1, :cond_2

    .line 4
    .line 5
    aget-object v1, p1, v0

    .line 6
    .line 7
    iget-object v2, p0, LH/p;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, LM/d;

    .line 10
    .line 11
    iget-boolean v3, v2, LM/d;->a:Z

    .line 12
    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    iget-object v3, v2, LM/d;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v3, Lk1/c;

    .line 18
    .line 19
    invoke-virtual {v3, v1}, Lk1/c;->a(Lo/n;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Lo/n;->a()Lo/m;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iget-object v4, v1, Lo/n;->k:Ljava/lang/String;

    .line 30
    .line 31
    const-string v5, "application/x-media3-cues"

    .line 32
    .line 33
    invoke-static {v5}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    iput-object v5, v3, Lo/m;->m:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v2, v2, LM/d;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v2, Lk1/c;

    .line 42
    .line 43
    invoke-virtual {v2, v1}, Lk1/c;->c(Lo/n;)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    iput v2, v3, Lo/m;->H:I

    .line 48
    .line 49
    new-instance v2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    iget-object v1, v1, Lo/n;->n:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    if-eqz v4, :cond_0

    .line 60
    .line 61
    const-string v1, " "

    .line 62
    .line 63
    invoke-virtual {v1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    const-string v1, ""

    .line 69
    .line 70
    :goto_1
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iput-object v1, v3, Lo/m;->j:Ljava/lang/String;

    .line 78
    .line 79
    const-wide v1, 0x7fffffffffffffffL

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    iput-wide v1, v3, Lo/m;->r:J

    .line 85
    .line 86
    new-instance v1, Lo/n;

    .line 87
    .line 88
    invoke-direct {v1, v3}, Lo/n;-><init>(Lo/m;)V

    .line 89
    .line 90
    .line 91
    :cond_1
    aput-object v1, p1, v0

    .line 92
    .line 93
    add-int/lit8 v0, v0, 0x1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    return-void
.end method

.method public static k(Lz/f;Ljava/util/regex/Pattern;Lo/n;)[Lo/n;
    .locals 7

    .line 1
    iget-object p0, p0, Lz/f;->b:Ljava/lang/String;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    filled-new-array {p2}, [Lo/n;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget v0, Lr/w;->a:I

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    const-string v1, ";"

    .line 14
    .line 15
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    array-length v0, p0

    .line 20
    new-array v0, v0, [Lo/n;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    :goto_0
    array-length v2, p0

    .line 24
    if-ge v1, v2, :cond_2

    .line 25
    .line 26
    aget-object v2, p0, v1

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    filled-new-array {p2}, [Lo/n;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_1
    const/4 v3, 0x1

    .line 44
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-virtual {p2}, Lo/n;->a()Lo/m;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    new-instance v5, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    iget-object v6, p2, Lo/n;->a:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v6, ":"

    .line 67
    .line 68
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    iput-object v5, v4, Lo/m;->a:Ljava/lang/String;

    .line 79
    .line 80
    iput v3, v4, Lo/m;->G:I

    .line 81
    .line 82
    const/4 v3, 0x2

    .line 83
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iput-object v2, v4, Lo/m;->d:Ljava/lang/String;

    .line 88
    .line 89
    new-instance v2, Lo/n;

    .line 90
    .line 91
    invoke-direct {v2, v4}, Lo/n;-><init>(Lo/m;)V

    .line 92
    .line 93
    .line 94
    aput-object v2, v0, v1

    .line 95
    .line 96
    add-int/lit8 v1, v1, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_2
    return-object v0
.end method


# virtual methods
.method public final b(JLv/h0;)J
    .locals 6

    .line 1
    iget-object v0, p0, Ly/b;->A:[LM/j;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_1

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    iget v4, v3, LM/j;->j:I

    .line 10
    .line 11
    const/4 v5, 0x2

    .line 12
    if-ne v4, v5, :cond_0

    .line 13
    .line 14
    iget-object v0, v3, LM/j;->n:LM/k;

    .line 15
    .line 16
    invoke-interface {v0, p1, p2, p3}, LM/k;->b(JLv/h0;)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    return-wide p1

    .line 21
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-wide p1
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/b;->C:LL/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LL/m;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final e(I[I)I
    .locals 4

    .line 1
    aget p1, p2, p1

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    iget-object v1, p0, Ly/b;->t:[Ly/a;

    .line 8
    .line 9
    aget-object p1, v1, p1

    .line 10
    .line 11
    iget p1, p1, Ly/a;->e:I

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    array-length v3, p2

    .line 15
    if-ge v2, v3, :cond_2

    .line 16
    .line 17
    aget v3, p2, v2

    .line 18
    .line 19
    if-ne v3, p1, :cond_1

    .line 20
    .line 21
    aget-object v3, v1, v3

    .line 22
    .line 23
    iget v3, v3, Ly/a;->c:I

    .line 24
    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    return v2

    .line 28
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    :goto_1
    return v0
.end method

.method public final f(LL/z;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly/b;->z:LL/z;

    .line 2
    .line 3
    invoke-interface {p1, p0}, LL/z;->a(LL/A;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g()J
    .locals 2

    .line 1
    iget-object v0, p0, Ly/b;->C:LL/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LL/m;->g()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final h()J
    .locals 6

    .line 1
    iget-object v0, p0, Ly/b;->A:[LM/j;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_1

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    :try_start_0
    iget-boolean v5, v4, LM/j;->G:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    iput-boolean v2, v4, LM/j;->G:Z

    .line 16
    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    iget-wide v0, p0, Ly/b;->H:J

    .line 20
    .line 21
    return-wide v0

    .line 22
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    iput-boolean v2, v4, LM/j;->G:Z

    .line 27
    .line 28
    throw v0

    .line 29
    :cond_1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    return-wide v0
.end method

.method public final i([LO/t;[Z[LL/c0;[ZJ)J
    .locals 35

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    move-object/from16 v14, p1

    .line 4
    .line 5
    array-length v0, v14

    .line 6
    new-array v0, v0, [I

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    array-length v3, v14

    .line 11
    const/4 v4, -0x1

    .line 12
    if-ge v2, v3, :cond_1

    .line 13
    .line 14
    aget-object v3, v14, v2

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    iget-object v4, v5, Ly/b;->s:LL/k0;

    .line 19
    .line 20
    invoke-interface {v3}, LO/t;->l()Lo/P;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v4, v3}, LL/k0;->b(Lo/P;)I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    aput v3, v0, v2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    aput v4, v0, v2

    .line 32
    .line 33
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move v2, v1

    .line 37
    :goto_2
    array-length v3, v14

    .line 38
    const/16 v16, 0x0

    .line 39
    .line 40
    if-ge v2, v3, :cond_6

    .line 41
    .line 42
    aget-object v3, v14, v2

    .line 43
    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    aget-boolean v3, p2, v2

    .line 47
    .line 48
    if-nez v3, :cond_5

    .line 49
    .line 50
    :cond_2
    aget-object v3, p3, v2

    .line 51
    .line 52
    instance-of v6, v3, LM/j;

    .line 53
    .line 54
    if-eqz v6, :cond_3

    .line 55
    .line 56
    check-cast v3, LM/j;

    .line 57
    .line 58
    invoke-virtual {v3, v5}, LM/j;->B(Ly/b;)V

    .line 59
    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    instance-of v6, v3, LM/h;

    .line 63
    .line 64
    if-eqz v6, :cond_4

    .line 65
    .line 66
    check-cast v3, LM/h;

    .line 67
    .line 68
    iget-object v6, v3, LM/h;->n:LM/j;

    .line 69
    .line 70
    iget-object v7, v6, LM/j;->m:[Z

    .line 71
    .line 72
    iget v3, v3, LM/h;->l:I

    .line 73
    .line 74
    aget-boolean v7, v7, v3

    .line 75
    .line 76
    invoke-static {v7}, Lr/k;->g(Z)V

    .line 77
    .line 78
    .line 79
    iget-object v6, v6, LM/j;->m:[Z

    .line 80
    .line 81
    aput-boolean v1, v6, v3

    .line 82
    .line 83
    :cond_4
    :goto_3
    aput-object v16, p3, v2

    .line 84
    .line 85
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_6
    move v2, v1

    .line 89
    :goto_4
    array-length v3, v14

    .line 90
    const/4 v6, 0x1

    .line 91
    if-ge v2, v3, :cond_c

    .line 92
    .line 93
    aget-object v3, p3, v2

    .line 94
    .line 95
    instance-of v7, v3, LL/r;

    .line 96
    .line 97
    if-nez v7, :cond_7

    .line 98
    .line 99
    instance-of v3, v3, LM/h;

    .line 100
    .line 101
    if-eqz v3, :cond_b

    .line 102
    .line 103
    :cond_7
    invoke-virtual {v5, v2, v0}, Ly/b;->e(I[I)I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-ne v3, v4, :cond_8

    .line 108
    .line 109
    aget-object v3, p3, v2

    .line 110
    .line 111
    instance-of v3, v3, LL/r;

    .line 112
    .line 113
    goto :goto_6

    .line 114
    :cond_8
    aget-object v7, p3, v2

    .line 115
    .line 116
    instance-of v8, v7, LM/h;

    .line 117
    .line 118
    if-eqz v8, :cond_9

    .line 119
    .line 120
    check-cast v7, LM/h;

    .line 121
    .line 122
    iget-object v7, v7, LM/h;->j:LM/j;

    .line 123
    .line 124
    aget-object v3, p3, v3

    .line 125
    .line 126
    if-ne v7, v3, :cond_9

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_9
    move v6, v1

    .line 130
    :goto_5
    move v3, v6

    .line 131
    :goto_6
    if-nez v3, :cond_b

    .line 132
    .line 133
    aget-object v3, p3, v2

    .line 134
    .line 135
    instance-of v6, v3, LM/h;

    .line 136
    .line 137
    if-eqz v6, :cond_a

    .line 138
    .line 139
    check-cast v3, LM/h;

    .line 140
    .line 141
    iget-object v6, v3, LM/h;->n:LM/j;

    .line 142
    .line 143
    iget-object v7, v6, LM/j;->m:[Z

    .line 144
    .line 145
    iget v3, v3, LM/h;->l:I

    .line 146
    .line 147
    aget-boolean v7, v7, v3

    .line 148
    .line 149
    invoke-static {v7}, Lr/k;->g(Z)V

    .line 150
    .line 151
    .line 152
    iget-object v6, v6, LM/j;->m:[Z

    .line 153
    .line 154
    aput-boolean v1, v6, v3

    .line 155
    .line 156
    :cond_a
    aput-object v16, p3, v2

    .line 157
    .line 158
    :cond_b
    add-int/lit8 v2, v2, 0x1

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_c
    move v2, v1

    .line 162
    :goto_7
    array-length v3, v14

    .line 163
    if-ge v2, v3, :cond_18

    .line 164
    .line 165
    aget-object v24, v14, v2

    .line 166
    .line 167
    if-nez v24, :cond_d

    .line 168
    .line 169
    move-object/from16 v34, v0

    .line 170
    .line 171
    move/from16 v33, v1

    .line 172
    .line 173
    move/from16 v17, v2

    .line 174
    .line 175
    move-wide/from16 v0, p5

    .line 176
    .line 177
    goto/16 :goto_e

    .line 178
    .line 179
    :cond_d
    aget-object v3, p3, v2

    .line 180
    .line 181
    if-nez v3, :cond_16

    .line 182
    .line 183
    aput-boolean v6, p4, v2

    .line 184
    .line 185
    aget v3, v0, v2

    .line 186
    .line 187
    iget-object v7, v5, Ly/b;->t:[Ly/a;

    .line 188
    .line 189
    aget-object v3, v7, v3

    .line 190
    .line 191
    iget v7, v3, Ly/a;->c:I

    .line 192
    .line 193
    if-nez v7, :cond_15

    .line 194
    .line 195
    iget v7, v3, Ly/a;->f:I

    .line 196
    .line 197
    if-eq v7, v4, :cond_e

    .line 198
    .line 199
    move/from16 v30, v6

    .line 200
    .line 201
    goto :goto_8

    .line 202
    :cond_e
    move/from16 v30, v1

    .line 203
    .line 204
    :goto_8
    if-eqz v30, :cond_f

    .line 205
    .line 206
    iget-object v8, v5, Ly/b;->s:LL/k0;

    .line 207
    .line 208
    invoke-virtual {v8, v7}, LL/k0;->a(I)Lo/P;

    .line 209
    .line 210
    .line 211
    move-result-object v7

    .line 212
    move v8, v6

    .line 213
    goto :goto_9

    .line 214
    :cond_f
    move v8, v1

    .line 215
    move-object/from16 v7, v16

    .line 216
    .line 217
    :goto_9
    iget v9, v3, Ly/a;->g:I

    .line 218
    .line 219
    if-eq v9, v4, :cond_10

    .line 220
    .line 221
    iget-object v10, v5, Ly/b;->t:[Ly/a;

    .line 222
    .line 223
    aget-object v9, v10, v9

    .line 224
    .line 225
    iget-object v9, v9, Ly/a;->h:LS0/I;

    .line 226
    .line 227
    goto :goto_a

    .line 228
    :cond_10
    sget-object v9, LS0/I;->k:LS0/G;

    .line 229
    .line 230
    sget-object v9, LS0/Z;->n:LS0/Z;

    .line 231
    .line 232
    :goto_a
    invoke-virtual {v9}, Ljava/util/AbstractCollection;->size()I

    .line 233
    .line 234
    .line 235
    move-result v10

    .line 236
    add-int/2addr v10, v8

    .line 237
    new-array v8, v10, [Lo/n;

    .line 238
    .line 239
    new-array v10, v10, [I

    .line 240
    .line 241
    if-eqz v30, :cond_11

    .line 242
    .line 243
    iget-object v7, v7, Lo/P;->d:[Lo/n;

    .line 244
    .line 245
    aget-object v7, v7, v1

    .line 246
    .line 247
    aput-object v7, v8, v1

    .line 248
    .line 249
    const/4 v7, 0x5

    .line 250
    aput v7, v10, v1

    .line 251
    .line 252
    move v7, v6

    .line 253
    goto :goto_b

    .line 254
    :cond_11
    move v7, v1

    .line 255
    :goto_b
    new-instance v11, Ljava/util/ArrayList;

    .line 256
    .line 257
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 258
    .line 259
    .line 260
    move v12, v1

    .line 261
    :goto_c
    invoke-virtual {v9}, Ljava/util/AbstractCollection;->size()I

    .line 262
    .line 263
    .line 264
    move-result v13

    .line 265
    if-ge v12, v13, :cond_12

    .line 266
    .line 267
    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v13

    .line 271
    check-cast v13, Lo/n;

    .line 272
    .line 273
    aput-object v13, v8, v7

    .line 274
    .line 275
    const/16 v17, 0x3

    .line 276
    .line 277
    aput v17, v10, v7

    .line 278
    .line 279
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    add-int/2addr v7, v6

    .line 283
    add-int/lit8 v12, v12, 0x1

    .line 284
    .line 285
    goto :goto_c

    .line 286
    :cond_12
    iget-object v7, v5, Ly/b;->D:Lz/c;

    .line 287
    .line 288
    iget-boolean v7, v7, Lz/c;->d:Z

    .line 289
    .line 290
    if-eqz v7, :cond_13

    .line 291
    .line 292
    if-eqz v30, :cond_13

    .line 293
    .line 294
    iget-object v7, v5, Ly/b;->v:Ly/n;

    .line 295
    .line 296
    new-instance v9, Ly/m;

    .line 297
    .line 298
    iget-object v12, v7, Ly/n;->j:LP/e;

    .line 299
    .line 300
    invoke-direct {v9, v7, v12}, Ly/m;-><init>(Ly/n;LP/e;)V

    .line 301
    .line 302
    .line 303
    move-object/from16 v32, v9

    .line 304
    .line 305
    goto :goto_d

    .line 306
    :cond_13
    move-object/from16 v32, v16

    .line 307
    .line 308
    :goto_d
    iget-object v7, v5, Ly/b;->k:LH/p;

    .line 309
    .line 310
    iget-object v9, v5, Ly/b;->q:LP/q;

    .line 311
    .line 312
    iget-object v12, v5, Ly/b;->D:Lz/c;

    .line 313
    .line 314
    iget-object v13, v5, Ly/b;->o:LL/T;

    .line 315
    .line 316
    iget v1, v5, Ly/b;->E:I

    .line 317
    .line 318
    iget-object v4, v3, Ly/a;->a:[I

    .line 319
    .line 320
    iget v6, v3, Ly/a;->b:I

    .line 321
    .line 322
    move-object/from16 v34, v0

    .line 323
    .line 324
    move/from16 v22, v1

    .line 325
    .line 326
    iget-wide v0, v5, Ly/b;->p:J

    .line 327
    .line 328
    move-wide/from16 v27, v0

    .line 329
    .line 330
    iget-object v0, v5, Ly/b;->l:Lt/z;

    .line 331
    .line 332
    iget-object v1, v7, LH/p;->k:Ljava/lang/Object;

    .line 333
    .line 334
    check-cast v1, Lt/g;

    .line 335
    .line 336
    invoke-interface {v1}, Lt/g;->e()Lt/h;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    if-eqz v0, :cond_14

    .line 341
    .line 342
    invoke-interface {v1, v0}, Lt/h;->p(Lt/z;)V

    .line 343
    .line 344
    .line 345
    :cond_14
    new-instance v17, Ly/j;

    .line 346
    .line 347
    iget-object v0, v7, LH/p;->l:Ljava/lang/Object;

    .line 348
    .line 349
    move-object/from16 v18, v0

    .line 350
    .line 351
    check-cast v18, LM/d;

    .line 352
    .line 353
    iget v0, v7, LH/p;->j:I

    .line 354
    .line 355
    move/from16 v29, v0

    .line 356
    .line 357
    move-object/from16 v26, v1

    .line 358
    .line 359
    move-object/from16 v23, v4

    .line 360
    .line 361
    move/from16 v25, v6

    .line 362
    .line 363
    move-object/from16 v19, v9

    .line 364
    .line 365
    move-object/from16 v31, v11

    .line 366
    .line 367
    move-object/from16 v20, v12

    .line 368
    .line 369
    move-object/from16 v21, v13

    .line 370
    .line 371
    invoke-direct/range {v17 .. v32}, Ly/j;-><init>(LM/d;LP/q;Lz/c;LL/T;I[ILO/t;ILt/h;JIZLjava/util/ArrayList;Ly/m;)V

    .line 372
    .line 373
    .line 374
    new-instance v0, LM/j;

    .line 375
    .line 376
    iget v1, v3, Ly/a;->b:I

    .line 377
    .line 378
    iget-object v6, v5, Ly/b;->r:LP/e;

    .line 379
    .line 380
    iget-object v9, v5, Ly/b;->m:LA/j;

    .line 381
    .line 382
    move v3, v2

    .line 383
    move-object v2, v10

    .line 384
    iget-object v10, v5, Ly/b;->y:LA/f;

    .line 385
    .line 386
    iget-object v11, v5, Ly/b;->n:LB/k;

    .line 387
    .line 388
    iget-object v12, v5, Ly/b;->x:LA/f;

    .line 389
    .line 390
    iget-boolean v13, v5, Ly/b;->G:Z

    .line 391
    .line 392
    move-object/from16 v4, v17

    .line 393
    .line 394
    move-object/from16 v15, v32

    .line 395
    .line 396
    const/16 v33, 0x0

    .line 397
    .line 398
    move/from16 v17, v3

    .line 399
    .line 400
    move-object v3, v8

    .line 401
    move-wide/from16 v7, p5

    .line 402
    .line 403
    invoke-direct/range {v0 .. v13}, LM/j;-><init>(I[I[Lo/n;LM/k;LL/d0;LP/e;JLA/j;LA/f;LB/k;LA/f;Z)V

    .line 404
    .line 405
    .line 406
    move-object v2, v0

    .line 407
    move-wide v0, v7

    .line 408
    monitor-enter p0

    .line 409
    :try_start_0
    iget-object v3, v5, Ly/b;->w:Ljava/util/IdentityHashMap;

    .line 410
    .line 411
    invoke-virtual {v3, v2, v15}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 415
    aput-object v2, p3, v17

    .line 416
    .line 417
    goto :goto_e

    .line 418
    :catchall_0
    move-exception v0

    .line 419
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 420
    throw v0

    .line 421
    :cond_15
    move-object/from16 v34, v0

    .line 422
    .line 423
    move/from16 v33, v1

    .line 424
    .line 425
    move/from16 v17, v2

    .line 426
    .line 427
    move-object/from16 v2, v24

    .line 428
    .line 429
    move-wide/from16 v0, p5

    .line 430
    .line 431
    const/4 v4, 0x2

    .line 432
    if-ne v7, v4, :cond_17

    .line 433
    .line 434
    iget-object v4, v5, Ly/b;->F:Ljava/util/List;

    .line 435
    .line 436
    iget v3, v3, Ly/a;->d:I

    .line 437
    .line 438
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v3

    .line 442
    check-cast v3, Lz/g;

    .line 443
    .line 444
    invoke-interface {v2}, LO/t;->l()Lo/P;

    .line 445
    .line 446
    .line 447
    move-result-object v2

    .line 448
    iget-object v2, v2, Lo/P;->d:[Lo/n;

    .line 449
    .line 450
    aget-object v2, v2, v33

    .line 451
    .line 452
    new-instance v4, Ly/k;

    .line 453
    .line 454
    iget-object v6, v5, Ly/b;->D:Lz/c;

    .line 455
    .line 456
    iget-boolean v6, v6, Lz/c;->d:Z

    .line 457
    .line 458
    invoke-direct {v4, v3, v2, v6}, Ly/k;-><init>(Lz/g;Lo/n;Z)V

    .line 459
    .line 460
    .line 461
    aput-object v4, p3, v17

    .line 462
    .line 463
    goto :goto_e

    .line 464
    :cond_16
    move-object/from16 v34, v0

    .line 465
    .line 466
    move/from16 v33, v1

    .line 467
    .line 468
    move/from16 v17, v2

    .line 469
    .line 470
    move-object/from16 v2, v24

    .line 471
    .line 472
    move-wide/from16 v0, p5

    .line 473
    .line 474
    instance-of v4, v3, LM/j;

    .line 475
    .line 476
    if-eqz v4, :cond_17

    .line 477
    .line 478
    check-cast v3, LM/j;

    .line 479
    .line 480
    iget-object v3, v3, LM/j;->n:LM/k;

    .line 481
    .line 482
    check-cast v3, Ly/j;

    .line 483
    .line 484
    iput-object v2, v3, Ly/j;->j:LO/t;

    .line 485
    .line 486
    :cond_17
    :goto_e
    add-int/lit8 v2, v17, 0x1

    .line 487
    .line 488
    move/from16 v1, v33

    .line 489
    .line 490
    move-object/from16 v0, v34

    .line 491
    .line 492
    const/4 v4, -0x1

    .line 493
    const/4 v6, 0x1

    .line 494
    goto/16 :goto_7

    .line 495
    .line 496
    :cond_18
    move-object/from16 v34, v0

    .line 497
    .line 498
    move/from16 v33, v1

    .line 499
    .line 500
    move-wide/from16 v0, p5

    .line 501
    .line 502
    move/from16 v2, v33

    .line 503
    .line 504
    :goto_f
    array-length v3, v14

    .line 505
    if-ge v2, v3, :cond_1e

    .line 506
    .line 507
    aget-object v3, p3, v2

    .line 508
    .line 509
    if-nez v3, :cond_1d

    .line 510
    .line 511
    aget-object v3, v14, v2

    .line 512
    .line 513
    if-eqz v3, :cond_1d

    .line 514
    .line 515
    aget v3, v34, v2

    .line 516
    .line 517
    iget-object v4, v5, Ly/b;->t:[Ly/a;

    .line 518
    .line 519
    aget-object v3, v4, v3

    .line 520
    .line 521
    iget v4, v3, Ly/a;->c:I

    .line 522
    .line 523
    const/4 v6, 0x1

    .line 524
    if-ne v4, v6, :cond_1c

    .line 525
    .line 526
    move-object/from16 v4, v34

    .line 527
    .line 528
    invoke-virtual {v5, v2, v4}, Ly/b;->e(I[I)I

    .line 529
    .line 530
    .line 531
    move-result v7

    .line 532
    const/4 v8, -0x1

    .line 533
    if-ne v7, v8, :cond_19

    .line 534
    .line 535
    new-instance v3, LL/r;

    .line 536
    .line 537
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 538
    .line 539
    .line 540
    aput-object v3, p3, v2

    .line 541
    .line 542
    goto :goto_12

    .line 543
    :cond_19
    aget-object v7, p3, v7

    .line 544
    .line 545
    check-cast v7, LM/j;

    .line 546
    .line 547
    iget v3, v3, Ly/a;->b:I

    .line 548
    .line 549
    iget-object v9, v7, LM/j;->m:[Z

    .line 550
    .line 551
    iget-object v10, v7, LM/j;->w:[LL/b0;

    .line 552
    .line 553
    move/from16 v11, v33

    .line 554
    .line 555
    :goto_10
    array-length v12, v10

    .line 556
    if-ge v11, v12, :cond_1b

    .line 557
    .line 558
    iget-object v12, v7, LM/j;->k:[I

    .line 559
    .line 560
    aget v12, v12, v11

    .line 561
    .line 562
    if-ne v12, v3, :cond_1a

    .line 563
    .line 564
    aget-boolean v3, v9, v11

    .line 565
    .line 566
    xor-int/2addr v3, v6

    .line 567
    invoke-static {v3}, Lr/k;->g(Z)V

    .line 568
    .line 569
    .line 570
    aput-boolean v6, v9, v11

    .line 571
    .line 572
    aget-object v3, v10, v11

    .line 573
    .line 574
    invoke-virtual {v3, v0, v1, v6}, LL/b0;->A(JZ)Z

    .line 575
    .line 576
    .line 577
    new-instance v3, LM/h;

    .line 578
    .line 579
    aget-object v9, v10, v11

    .line 580
    .line 581
    invoke-direct {v3, v7, v7, v9, v11}, LM/h;-><init>(LM/j;LM/j;LL/b0;I)V

    .line 582
    .line 583
    .line 584
    aput-object v3, p3, v2

    .line 585
    .line 586
    goto :goto_12

    .line 587
    :cond_1a
    add-int/lit8 v11, v11, 0x1

    .line 588
    .line 589
    goto :goto_10

    .line 590
    :cond_1b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 591
    .line 592
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 593
    .line 594
    .line 595
    throw v0

    .line 596
    :cond_1c
    move-object/from16 v4, v34

    .line 597
    .line 598
    :goto_11
    const/4 v8, -0x1

    .line 599
    goto :goto_12

    .line 600
    :cond_1d
    move-object/from16 v4, v34

    .line 601
    .line 602
    const/4 v6, 0x1

    .line 603
    goto :goto_11

    .line 604
    :goto_12
    add-int/lit8 v2, v2, 0x1

    .line 605
    .line 606
    move-object/from16 v34, v4

    .line 607
    .line 608
    goto :goto_f

    .line 609
    :cond_1e
    new-instance v2, Ljava/util/ArrayList;

    .line 610
    .line 611
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 612
    .line 613
    .line 614
    new-instance v3, Ljava/util/ArrayList;

    .line 615
    .line 616
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 617
    .line 618
    .line 619
    move-object/from16 v15, p3

    .line 620
    .line 621
    array-length v4, v15

    .line 622
    move/from16 v6, v33

    .line 623
    .line 624
    :goto_13
    if-ge v6, v4, :cond_21

    .line 625
    .line 626
    aget-object v7, v15, v6

    .line 627
    .line 628
    instance-of v8, v7, LM/j;

    .line 629
    .line 630
    if-eqz v8, :cond_1f

    .line 631
    .line 632
    check-cast v7, LM/j;

    .line 633
    .line 634
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 635
    .line 636
    .line 637
    goto :goto_14

    .line 638
    :cond_1f
    instance-of v8, v7, Ly/k;

    .line 639
    .line 640
    if-eqz v8, :cond_20

    .line 641
    .line 642
    check-cast v7, Ly/k;

    .line 643
    .line 644
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 645
    .line 646
    .line 647
    :cond_20
    :goto_14
    add-int/lit8 v6, v6, 0x1

    .line 648
    .line 649
    goto :goto_13

    .line 650
    :cond_21
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 651
    .line 652
    .line 653
    move-result v4

    .line 654
    new-array v4, v4, [LM/j;

    .line 655
    .line 656
    iput-object v4, v5, Ly/b;->A:[LM/j;

    .line 657
    .line 658
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 659
    .line 660
    .line 661
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 662
    .line 663
    .line 664
    move-result v4

    .line 665
    new-array v4, v4, [Ly/k;

    .line 666
    .line 667
    iput-object v4, v5, Ly/b;->B:[Ly/k;

    .line 668
    .line 669
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 670
    .line 671
    .line 672
    iget-object v3, v5, Ly/b;->u:LB/k;

    .line 673
    .line 674
    new-instance v4, Lw/b;

    .line 675
    .line 676
    const/16 v6, 0x14

    .line 677
    .line 678
    invoke-direct {v4, v6}, Lw/b;-><init>(I)V

    .line 679
    .line 680
    .line 681
    invoke-static {v2, v4}, LS0/r;->u(Ljava/util/List;LR0/d;)Ljava/util/AbstractList;

    .line 682
    .line 683
    .line 684
    move-result-object v4

    .line 685
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 686
    .line 687
    .line 688
    new-instance v3, LL/m;

    .line 689
    .line 690
    invoke-direct {v3, v2, v4}, LL/m;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 691
    .line 692
    .line 693
    iput-object v3, v5, Ly/b;->C:LL/m;

    .line 694
    .line 695
    iget-boolean v2, v5, Ly/b;->G:Z

    .line 696
    .line 697
    if-eqz v2, :cond_22

    .line 698
    .line 699
    move/from16 v2, v33

    .line 700
    .line 701
    iput-boolean v2, v5, Ly/b;->G:Z

    .line 702
    .line 703
    iput-wide v0, v5, Ly/b;->H:J

    .line 704
    .line 705
    :cond_22
    return-wide v0
.end method

.method public final n()LL/k0;
    .locals 1

    .line 1
    iget-object v0, p0, Ly/b;->s:LL/k0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o(Lv/M;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/b;->C:LL/m;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LL/m;->o(Lv/M;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final p()J
    .locals 2

    .line 1
    iget-object v0, p0, Ly/b;->C:LL/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LL/m;->p()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final q()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/b;->q:LP/q;

    .line 2
    .line 3
    invoke-interface {v0}, LP/q;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(LL/e0;)V
    .locals 0

    .line 1
    iget-object p1, p0, Ly/b;->z:LL/z;

    .line 2
    .line 3
    invoke-interface {p1, p0}, LL/d0;->s(LL/e0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final t(J)J
    .locals 6

    .line 1
    iget-object v0, p0, Ly/b;->A:[LM/j;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_0

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    invoke-virtual {v4, p1, p2}, LM/j;->C(J)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v3, v3, 0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Ly/b;->B:[Ly/k;

    .line 17
    .line 18
    array-length v1, v0

    .line 19
    :goto_1
    if-ge v2, v1, :cond_2

    .line 20
    .line 21
    aget-object v3, v0, v2

    .line 22
    .line 23
    iget-object v4, v3, Ly/k;->l:[J

    .line 24
    .line 25
    const/4 v5, 0x1

    .line 26
    invoke-static {v4, p1, p2, v5}, Lr/w;->a([JJZ)I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    iput v4, v3, Ly/k;->p:I

    .line 31
    .line 32
    iget-boolean v5, v3, Ly/k;->m:Z

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    iget-object v5, v3, Ly/k;->l:[J

    .line 37
    .line 38
    array-length v5, v5

    .line 39
    if-ne v4, v5, :cond_1

    .line 40
    .line 41
    move-wide v4, p1

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    :goto_2
    iput-wide v4, v3, Ly/k;->q:J

    .line 49
    .line 50
    add-int/lit8 v2, v2, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    return-wide p1
.end method

.method public final u(J)V
    .locals 4

    .line 1
    iget-object v0, p0, Ly/b;->A:[LM/j;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    invoke-virtual {v3, p1, p2}, LM/j;->u(J)V

    .line 10
    .line 11
    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public final v(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/b;->C:LL/m;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LL/m;->v(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
