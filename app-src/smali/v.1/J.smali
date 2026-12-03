.class public final Lv/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;
.implements LL/z;
.implements Lv/c0;


# static fields
.field public static final f0:J


# instance fields
.field public final A:Lv/u;

.field public final B:Lv/Q;

.field public final C:Lv/a0;

.field public final D:Lv/i;

.field public final E:J

.field public final F:Lw/j;

.field public final G:Lw/c;

.field public final H:Lr/s;

.field public I:Lv/h0;

.field public J:Lv/b0;

.field public K:Lv/G;

.field public L:Z

.field public M:Z

.field public N:Z

.field public O:Z

.field public P:J

.field public Q:Z

.field public R:I

.field public S:Z

.field public T:Z

.field public U:Z

.field public V:Z

.field public W:I

.field public X:Lv/I;

.field public Y:J

.field public Z:J

.field public a0:I

.field public b0:Z

.field public c0:Lv/m;

.field public d0:J

.field public e0:Lv/o;

.field public final j:[Lv/f;

.field public final k:Ljava/util/Set;

.field public final l:[Lv/f;

.field public final m:[Z

.field public final n:LO/w;

.field public final o:LO/x;

.field public final p:Lv/k;

.field public final q:LP/d;

.field public final r:Lr/s;

.field public final s:Lr/n;

.field public final t:Landroid/os/Looper;

.field public final u:Lo/N;

.field public final v:Lo/M;

.field public final w:J

.field public final x:Lb1/g;

.field public final y:Ljava/util/ArrayList;

.field public final z:Lr/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x2710

    .line 2
    .line 3
    invoke-static {v0, v1}, Lr/w;->V(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sput-wide v0, Lv/J;->f0:J

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>([Lv/f;LO/w;LO/x;Lv/k;LP/d;ILw/c;Lv/h0;Lv/i;JLandroid/os/Looper;Lr/q;Lv/u;Lw/j;Lv/o;)V
    .locals 9

    move-object/from16 v2, p7

    move-object/from16 v3, p13

    move-object/from16 v4, p15

    move-object/from16 v5, p16

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v6, p14

    .line 2
    iput-object v6, p0, Lv/J;->A:Lv/u;

    .line 3
    iput-object p1, p0, Lv/J;->j:[Lv/f;

    .line 4
    iput-object p2, p0, Lv/J;->n:LO/w;

    .line 5
    iput-object p3, p0, Lv/J;->o:LO/x;

    .line 6
    iput-object p4, p0, Lv/J;->p:Lv/k;

    .line 7
    iput-object p5, p0, Lv/J;->q:LP/d;

    .line 8
    iput p6, p0, Lv/J;->R:I

    const/4 v6, 0x0

    .line 9
    iput-boolean v6, p0, Lv/J;->S:Z

    move-object/from16 v7, p8

    .line 10
    iput-object v7, p0, Lv/J;->I:Lv/h0;

    move-object/from16 v7, p9

    .line 11
    iput-object v7, p0, Lv/J;->D:Lv/i;

    move-wide/from16 v7, p10

    .line 12
    iput-wide v7, p0, Lv/J;->E:J

    .line 13
    iput-boolean v6, p0, Lv/J;->M:Z

    .line 14
    iput-object v3, p0, Lv/J;->z:Lr/q;

    .line 15
    iput-object v4, p0, Lv/J;->F:Lw/j;

    .line 16
    iput-object v5, p0, Lv/J;->e0:Lv/o;

    .line 17
    iput-object v2, p0, Lv/J;->G:Lw/c;

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    iput-wide v7, p0, Lv/J;->d0:J

    .line 19
    iput-wide v7, p0, Lv/J;->P:J

    .line 20
    iget-wide v7, p4, Lv/k;->g:J

    .line 21
    iput-wide v7, p0, Lv/J;->w:J

    .line 22
    sget-object v0, Lo/O;->a:Lo/L;

    .line 23
    invoke-static {p3}, Lv/b0;->i(LO/x;)Lv/b0;

    move-result-object p3

    iput-object p3, p0, Lv/J;->J:Lv/b0;

    .line 24
    new-instance v0, Lv/G;

    invoke-direct {v0, p3}, Lv/G;-><init>(Lv/b0;)V

    iput-object v0, p0, Lv/J;->K:Lv/G;

    .line 25
    array-length p3, p1

    new-array p3, p3, [Lv/f;

    iput-object p3, p0, Lv/J;->l:[Lv/f;

    .line 26
    array-length p3, p1

    new-array p3, p3, [Z

    iput-object p3, p0, Lv/J;->m:[Z

    .line 27
    move-object p3, p2

    check-cast p3, LO/r;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move v0, v6

    .line 28
    :goto_0
    array-length v7, p1

    if-ge v0, v7, :cond_0

    .line 29
    aget-object v7, p1, v0

    .line 30
    iput v0, v7, Lv/f;->n:I

    .line 31
    iput-object v4, v7, Lv/f;->o:Lw/j;

    .line 32
    iput-object v3, v7, Lv/f;->p:Lr/q;

    .line 33
    iget-object v8, p0, Lv/J;->l:[Lv/f;

    aput-object v7, v8, v0

    .line 34
    iget-object v7, p0, Lv/J;->l:[Lv/f;

    aget-object v7, v7, v0

    .line 35
    iget-object v8, v7, Lv/f;->j:Ljava/lang/Object;

    monitor-enter v8

    .line 36
    :try_start_0
    iput-object p3, v7, Lv/f;->z:LO/r;

    .line 37
    monitor-exit v8

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    monitor-exit v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 38
    :cond_0
    new-instance p1, Lb1/g;

    invoke-direct {p1, p0, v3}, Lb1/g;-><init>(Lv/J;Lr/q;)V

    iput-object p1, p0, Lv/J;->x:Lb1/g;

    .line 39
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lv/J;->y:Ljava/util/ArrayList;

    .line 40
    new-instance p1, Ljava/util/IdentityHashMap;

    invoke-direct {p1}, Ljava/util/IdentityHashMap;-><init>()V

    .line 41
    invoke-static {p1}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object p1

    .line 42
    iput-object p1, p0, Lv/J;->k:Ljava/util/Set;

    .line 43
    new-instance p1, Lo/N;

    invoke-direct {p1}, Lo/N;-><init>()V

    iput-object p1, p0, Lv/J;->u:Lo/N;

    .line 44
    new-instance p1, Lo/M;

    invoke-direct {p1}, Lo/M;-><init>()V

    iput-object p1, p0, Lv/J;->v:Lo/M;

    .line 45
    iput-object p0, p2, LO/w;->a:Lv/J;

    .line 46
    iput-object p5, p2, LO/w;->b:LP/d;

    const/4 p1, 0x1

    .line 47
    iput-boolean p1, p0, Lv/J;->b0:Z

    const/4 p2, 0x0

    move-object/from16 p3, p12

    .line 48
    invoke-virtual {v3, p3, p2}, Lr/q;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Lr/s;

    move-result-object p2

    iput-object p2, p0, Lv/J;->H:Lr/s;

    .line 49
    new-instance p3, Lv/Q;

    new-instance v0, LE/w;

    const/16 v1, 0x13

    invoke-direct {v0, p0, v1}, LE/w;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p3, v2, p2, v0, v5}, Lv/Q;-><init>(Lw/c;Lr/s;LE/w;Lv/o;)V

    iput-object p3, p0, Lv/J;->B:Lv/Q;

    .line 50
    new-instance p3, Lv/a0;

    invoke-direct {p3, p0, v2, p2, v4}, Lv/a0;-><init>(Lv/J;Lw/c;Lr/s;Lw/j;)V

    iput-object p3, p0, Lv/J;->C:Lv/a0;

    .line 51
    new-instance p2, Lr/n;

    invoke-direct {p2}, Lr/n;-><init>()V

    iput-object p2, p0, Lv/J;->s:Lr/n;

    .line 52
    iget-object p3, p2, Lr/n;->d:Ljava/lang/Object;

    monitor-enter p3

    .line 53
    :try_start_1
    iget-object v0, p2, Lr/n;->b:Ljava/lang/Object;

    check-cast v0, Landroid/os/Looper;

    if-nez v0, :cond_2

    .line 54
    iget v0, p2, Lr/n;->a:I

    if-nez v0, :cond_1

    iget-object v0, p2, Lr/n;->c:Ljava/lang/Object;

    check-cast v0, Landroid/os/HandlerThread;

    if-nez v0, :cond_1

    move v6, p1

    :cond_1
    invoke-static {v6}, Lr/k;->g(Z)V

    .line 55
    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "ExoPlayer:Playback"

    const/16 v2, -0x10

    invoke-direct {v0, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    iput-object v0, p2, Lr/n;->c:Ljava/lang/Object;

    .line 56
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 57
    iget-object v0, p2, Lr/n;->c:Ljava/lang/Object;

    check-cast v0, Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    iput-object v0, p2, Lr/n;->b:Ljava/lang/Object;

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object p1, v0

    goto :goto_2

    .line 58
    :cond_2
    :goto_1
    iget v0, p2, Lr/n;->a:I

    add-int/2addr v0, p1

    iput v0, p2, Lr/n;->a:I

    .line 59
    iget-object p1, p2, Lr/n;->b:Ljava/lang/Object;

    check-cast p1, Landroid/os/Looper;

    monitor-exit p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 60
    iput-object p1, p0, Lv/J;->t:Landroid/os/Looper;

    .line 61
    invoke-virtual {v3, p1, p0}, Lr/q;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Lr/s;

    move-result-object p1

    iput-object p1, p0, Lv/J;->r:Lr/s;

    return-void

    .line 62
    :goto_2
    :try_start_2
    monitor-exit p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1
.end method

.method public static J(Lo/O;Lv/I;ZIZLo/N;Lo/M;)Landroid/util/Pair;
    .locals 9

    .line 1
    iget-object v0, p1, Lv/I;->a:Lo/O;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo/O;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_2

    .line 10
    .line 11
    :cond_0
    invoke-virtual {v0}, Lo/O;->p()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    move-object v2, p0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move-object v2, v0

    .line 20
    :goto_0
    :try_start_0
    iget v5, p1, Lv/I;->b:I

    .line 21
    .line 22
    iget-wide v6, p1, Lv/I;->c:J

    .line 23
    .line 24
    move-object v3, p5

    .line 25
    move-object v4, p6

    .line 26
    invoke-virtual/range {v2 .. v7}, Lo/O;->i(Lo/N;Lo/M;IJ)Landroid/util/Pair;

    .line 27
    .line 28
    .line 29
    move-result-object p5
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    move-object v5, v4

    .line 31
    move-object v4, v3

    .line 32
    invoke-virtual {p0, v2}, Lo/O;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p6

    .line 36
    if-eqz p6, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    iget-object p6, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {p0, p6}, Lo/O;->b(Ljava/lang/Object;)I

    .line 42
    .line 43
    .line 44
    move-result p6

    .line 45
    const/4 v0, -0x1

    .line 46
    if-eq p6, v0, :cond_4

    .line 47
    .line 48
    iget-object p2, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-virtual {v2, p2, v5}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iget-boolean p2, p2, Lo/M;->f:Z

    .line 55
    .line 56
    if-eqz p2, :cond_3

    .line 57
    .line 58
    iget p2, v5, Lo/M;->c:I

    .line 59
    .line 60
    const-wide/16 p3, 0x0

    .line 61
    .line 62
    invoke-virtual {v2, p2, v4, p3, p4}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    iget p2, p2, Lo/N;->n:I

    .line 67
    .line 68
    iget-object p3, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-virtual {v2, p3}, Lo/O;->b(Ljava/lang/Object;)I

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    if-ne p2, p3, :cond_3

    .line 75
    .line 76
    iget-object p2, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-virtual {p0, p2, v5}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    iget v6, p2, Lo/M;->c:I

    .line 83
    .line 84
    iget-wide v7, p1, Lv/I;->c:J

    .line 85
    .line 86
    move-object v3, p0

    .line 87
    invoke-virtual/range {v3 .. v8}, Lo/O;->i(Lo/N;Lo/M;IJ)Landroid/util/Pair;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_3
    :goto_1
    return-object p5

    .line 93
    :cond_4
    move-object v3, p0

    .line 94
    if-eqz p2, :cond_5

    .line 95
    .line 96
    iget-object p0, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 97
    .line 98
    move p2, p3

    .line 99
    move p3, p4

    .line 100
    move-object p5, v2

    .line 101
    move-object p6, v3

    .line 102
    move-object p1, v5

    .line 103
    move-object p4, p0

    .line 104
    move-object p0, v4

    .line 105
    invoke-static/range {p0 .. p6}, Lv/J;->K(Lo/N;Lo/M;IZLjava/lang/Object;Lo/O;Lo/O;)I

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    if-eq v6, v0, :cond_5

    .line 110
    .line 111
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    invoke-virtual/range {v3 .. v8}, Lo/O;->i(Lo/N;Lo/M;IJ)Landroid/util/Pair;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0

    .line 121
    :catch_0
    :cond_5
    :goto_2
    const/4 p0, 0x0

    .line 122
    return-object p0
.end method

.method public static K(Lo/N;Lo/M;IZLjava/lang/Object;Lo/O;Lo/O;)I
    .locals 12

    .line 1
    move-object v3, p0

    .line 2
    move-object v2, p1

    .line 3
    move-object/from16 v0, p4

    .line 4
    .line 5
    move-object/from16 v1, p5

    .line 6
    .line 7
    move-object/from16 v6, p6

    .line 8
    .line 9
    invoke-virtual {v1, v0, p1}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    iget v4, v4, Lo/M;->c:I

    .line 14
    .line 15
    const-wide/16 v7, 0x0

    .line 16
    .line 17
    invoke-virtual {v1, v4, p0, v7, v8}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    iget-object v4, v4, Lo/N;->a:Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    move v5, v9

    .line 25
    :goto_0
    invoke-virtual {v6}, Lo/O;->o()I

    .line 26
    .line 27
    .line 28
    move-result v10

    .line 29
    if-ge v5, v10, :cond_1

    .line 30
    .line 31
    invoke-virtual {v6, v5, p0, v7, v8}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 32
    .line 33
    .line 34
    move-result-object v10

    .line 35
    iget-object v10, v10, Lo/N;->a:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-virtual {v10, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v10

    .line 41
    if-eqz v10, :cond_0

    .line 42
    .line 43
    return v5

    .line 44
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {v1, v0}, Lo/O;->b(Ljava/lang/Object;)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-virtual {v1}, Lo/O;->h()I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    const/4 v8, -0x1

    .line 56
    move v11, v8

    .line 57
    move v10, v9

    .line 58
    :goto_1
    if-ge v10, v7, :cond_3

    .line 59
    .line 60
    if-ne v11, v8, :cond_3

    .line 61
    .line 62
    move-object v4, v1

    .line 63
    move v1, v0

    .line 64
    move-object v0, v4

    .line 65
    move v4, p2

    .line 66
    move v5, p3

    .line 67
    invoke-virtual/range {v0 .. v5}, Lo/O;->d(ILo/M;Lo/N;IZ)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-ne v1, v8, :cond_2

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_2
    invoke-virtual {v0, v1}, Lo/O;->l(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v6, v3}, Lo/O;->b(Ljava/lang/Object;)I

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    add-int/lit8 v10, v10, 0x1

    .line 83
    .line 84
    move v3, v1

    .line 85
    move-object v1, v0

    .line 86
    move v0, v3

    .line 87
    move-object v3, p0

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    :goto_2
    if-ne v11, v8, :cond_4

    .line 90
    .line 91
    return v8

    .line 92
    :cond_4
    invoke-virtual {v6, v11, p1, v9}, Lo/O;->f(ILo/M;Z)Lo/M;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget v0, v0, Lo/M;->c:I

    .line 97
    .line 98
    return v0
.end method

.method public static R(Lv/f;J)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lv/f;->w:Z

    .line 3
    .line 4
    instance-of v0, p0, LN/d;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p0, LN/d;

    .line 9
    .line 10
    iget-boolean v0, p0, Lv/f;->w:Z

    .line 11
    .line 12
    invoke-static {v0}, Lr/k;->g(Z)V

    .line 13
    .line 14
    .line 15
    iput-wide p1, p0, LN/d;->S:J

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public static p(Lv/O;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_4

    .line 3
    .line 4
    :try_start_0
    iget-object v1, p0, Lv/O;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iget-boolean v2, p0, Lv/O;->e:Z

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    invoke-interface {v1}, LL/A;->q()V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v2, p0, Lv/O;->c:[LL/c0;

    .line 15
    .line 16
    array-length v3, v2

    .line 17
    move v4, v0

    .line 18
    :goto_0
    if-ge v4, v3, :cond_2

    .line 19
    .line 20
    aget-object v5, v2, v4

    .line 21
    .line 22
    if-eqz v5, :cond_1

    .line 23
    .line 24
    invoke-interface {v5}, LL/c0;->a()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    :goto_1
    iget-boolean p0, p0, Lv/O;->e:Z

    .line 31
    .line 32
    if-nez p0, :cond_3

    .line 33
    .line 34
    const-wide/16 v1, 0x0

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_3
    invoke-interface {v1}, LL/e0;->g()J

    .line 38
    .line 39
    .line 40
    move-result-wide v1

    .line 41
    :goto_2
    const-wide/high16 v3, -0x8000000000000000L

    .line 42
    .line 43
    cmp-long p0, v1, v3

    .line 44
    .line 45
    if-eqz p0, :cond_4

    .line 46
    .line 47
    const/4 p0, 0x1

    .line 48
    return p0

    .line 49
    :catch_0
    :cond_4
    return v0
.end method

.method public static q(Lv/f;)Z
    .locals 0

    .line 1
    iget p0, p0, Lv/f;->q:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method


# virtual methods
.method public final A()V
    .locals 10

    .line 1
    iget-object v0, p0, Lv/J;->K:Lv/G;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lv/G;->c(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0, v0, v0, v1}, Lv/J;->F(ZZZZ)V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lv/J;->p:Lv/k;

    .line 12
    .line 13
    iget-object v3, v2, Lv/k;->h:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v4}, Ljava/lang/Thread;->getId()J

    .line 20
    .line 21
    .line 22
    move-result-wide v4

    .line 23
    iget-wide v6, v2, Lv/k;->i:J

    .line 24
    .line 25
    const-wide/16 v8, -0x1

    .line 26
    .line 27
    cmp-long v8, v6, v8

    .line 28
    .line 29
    if-eqz v8, :cond_1

    .line 30
    .line 31
    cmp-long v6, v6, v4

    .line 32
    .line 33
    if-nez v6, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v6, v0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    move v6, v1

    .line 39
    :goto_1
    const-string v7, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper)."

    .line 40
    .line 41
    invoke-static {v7, v6}, Lr/k;->f(Ljava/lang/String;Z)V

    .line 42
    .line 43
    .line 44
    iput-wide v4, v2, Lv/k;->i:J

    .line 45
    .line 46
    iget-object v4, p0, Lv/J;->F:Lw/j;

    .line 47
    .line 48
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-nez v5, :cond_2

    .line 53
    .line 54
    new-instance v5, Lv/j;

    .line 55
    .line 56
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    :cond_2
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    check-cast v3, Lv/j;

    .line 67
    .line 68
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    iget v2, v2, Lv/k;->f:I

    .line 72
    .line 73
    const/4 v4, -0x1

    .line 74
    if-ne v2, v4, :cond_3

    .line 75
    .line 76
    const/high16 v2, 0xc80000

    .line 77
    .line 78
    :cond_3
    iput v2, v3, Lv/j;->b:I

    .line 79
    .line 80
    iput-boolean v0, v3, Lv/j;->a:Z

    .line 81
    .line 82
    iget-object v2, p0, Lv/J;->J:Lv/b0;

    .line 83
    .line 84
    iget-object v2, v2, Lv/b0;->a:Lo/O;

    .line 85
    .line 86
    invoke-virtual {v2}, Lo/O;->p()Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    const/4 v3, 0x2

    .line 91
    if-eqz v2, :cond_4

    .line 92
    .line 93
    const/4 v2, 0x4

    .line 94
    goto :goto_2

    .line 95
    :cond_4
    move v2, v3

    .line 96
    :goto_2
    invoke-virtual {p0, v2}, Lv/J;->b0(I)V

    .line 97
    .line 98
    .line 99
    iget-object v2, p0, Lv/J;->q:LP/d;

    .line 100
    .line 101
    check-cast v2, LP/h;

    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    iget-object v4, p0, Lv/J;->C:Lv/a0;

    .line 107
    .line 108
    iget-object v5, v4, Lv/a0;->b:Ljava/util/ArrayList;

    .line 109
    .line 110
    iget-boolean v6, v4, Lv/a0;->k:Z

    .line 111
    .line 112
    xor-int/2addr v6, v1

    .line 113
    invoke-static {v6}, Lr/k;->g(Z)V

    .line 114
    .line 115
    .line 116
    iput-object v2, v4, Lv/a0;->l:Lt/z;

    .line 117
    .line 118
    :goto_3
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-ge v0, v2, :cond_5

    .line 123
    .line 124
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    check-cast v2, Lv/Z;

    .line 129
    .line 130
    invoke-virtual {v4, v2}, Lv/a0;->e(Lv/Z;)V

    .line 131
    .line 132
    .line 133
    iget-object v6, v4, Lv/a0;->g:Ljava/util/HashSet;

    .line 134
    .line 135
    invoke-virtual {v6, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    add-int/lit8 v0, v0, 0x1

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_5
    iput-boolean v1, v4, Lv/a0;->k:Z

    .line 142
    .line 143
    iget-object v0, p0, Lv/J;->r:Lr/s;

    .line 144
    .line 145
    invoke-virtual {v0, v3}, Lr/s;->e(I)Z

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method public final B()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    :try_start_0
    invoke-virtual {p0, v1, v0, v1, v0}, Lv/J;->F(ZZZZ)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lv/J;->C()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lv/J;->p:Lv/k;

    .line 10
    .line 11
    iget-object v2, p0, Lv/J;->F:Lw/j;

    .line 12
    .line 13
    iget-object v3, v0, Lv/k;->h:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lv/k;->d()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v2, v0, Lv/k;->h:Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/util/HashMap;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    const-wide/16 v2, -0x1

    .line 33
    .line 34
    iput-wide v2, v0, Lv/k;->i:J

    .line 35
    .line 36
    :cond_1
    invoke-virtual {p0, v1}, Lv/J;->b0(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lv/J;->s:Lr/n;

    .line 40
    .line 41
    invoke-virtual {v0}, Lr/n;->f()V

    .line 42
    .line 43
    .line 44
    monitor-enter p0

    .line 45
    :try_start_1
    iput-boolean v1, p0, Lv/J;->L:Z

    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 48
    .line 49
    .line 50
    monitor-exit p0

    .line 51
    return-void

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    throw v0

    .line 55
    :catchall_1
    move-exception v0

    .line 56
    iget-object v2, p0, Lv/J;->s:Lr/n;

    .line 57
    .line 58
    invoke-virtual {v2}, Lr/n;->f()V

    .line 59
    .line 60
    .line 61
    monitor-enter p0

    .line 62
    :try_start_2
    iput-boolean v1, p0, Lv/J;->L:Z

    .line 63
    .line 64
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 65
    .line 66
    .line 67
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 68
    throw v0

    .line 69
    :catchall_2
    move-exception v0

    .line 70
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 71
    throw v0
.end method

.method public final C()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lv/J;->j:[Lv/f;

    .line 4
    .line 5
    array-length v2, v2

    .line 6
    if-ge v1, v2, :cond_1

    .line 7
    .line 8
    iget-object v2, p0, Lv/J;->l:[Lv/f;

    .line 9
    .line 10
    aget-object v2, v2, v1

    .line 11
    .line 12
    iget-object v3, v2, Lv/f;->j:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v3

    .line 15
    const/4 v4, 0x0

    .line 16
    :try_start_0
    iput-object v4, v2, Lv/f;->z:LO/r;

    .line 17
    .line 18
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    iget-object v2, p0, Lv/J;->j:[Lv/f;

    .line 20
    .line 21
    aget-object v2, v2, v1

    .line 22
    .line 23
    iget v3, v2, Lv/f;->q:I

    .line 24
    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    move v3, v0

    .line 30
    :goto_1
    invoke-static {v3}, Lr/k;->g(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Lv/f;->r()V

    .line 34
    .line 35
    .line 36
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    throw v0

    .line 42
    :cond_1
    return-void
.end method

.method public final D(IILL/f0;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lv/J;->K:Lv/G;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lv/G;->c(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lv/J;->C:Lv/a0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-ltz p1, :cond_0

    .line 14
    .line 15
    if-gt p1, p2, :cond_0

    .line 16
    .line 17
    iget-object v3, v0, Lv/a0;->b:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-gt p2, v3, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v1, v2

    .line 27
    :goto_0
    invoke-static {v1}, Lr/k;->c(Z)V

    .line 28
    .line 29
    .line 30
    iput-object p3, v0, Lv/a0;->j:LL/f0;

    .line 31
    .line 32
    invoke-virtual {v0, p1, p2}, Lv/a0;->g(II)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lv/a0;->b()Lo/O;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p0, p1, v2}, Lv/J;->l(Lo/O;Z)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final E()V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lv/J;->x:Lb1/g;

    .line 4
    .line 5
    invoke-virtual {v1}, Lb1/g;->d()Lo/F;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v1, v1, Lo/F;->a:F

    .line 10
    .line 11
    iget-object v2, v0, Lv/J;->B:Lv/Q;

    .line 12
    .line 13
    iget-object v3, v2, Lv/Q;->i:Lv/O;

    .line 14
    .line 15
    iget-object v2, v2, Lv/Q;->j:Lv/O;

    .line 16
    .line 17
    const/4 v10, 0x1

    .line 18
    const/4 v4, 0x0

    .line 19
    move-object v11, v3

    .line 20
    move v3, v10

    .line 21
    :goto_0
    if-eqz v11, :cond_e

    .line 22
    .line 23
    iget-boolean v5, v11, Lv/O;->e:Z

    .line 24
    .line 25
    if-nez v5, :cond_0

    .line 26
    .line 27
    goto/16 :goto_8

    .line 28
    .line 29
    :cond_0
    iget-object v5, v0, Lv/J;->J:Lv/b0;

    .line 30
    .line 31
    iget-object v6, v5, Lv/b0;->a:Lo/O;

    .line 32
    .line 33
    iget-boolean v5, v5, Lv/b0;->l:Z

    .line 34
    .line 35
    invoke-virtual {v11, v1, v6, v5}, Lv/O;->j(FLo/O;Z)LO/x;

    .line 36
    .line 37
    .line 38
    move-result-object v12

    .line 39
    iget-object v5, v0, Lv/J;->B:Lv/Q;

    .line 40
    .line 41
    iget-object v5, v5, Lv/Q;->i:Lv/O;

    .line 42
    .line 43
    if-ne v11, v5, :cond_1

    .line 44
    .line 45
    move-object v14, v12

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move-object v14, v4

    .line 48
    :goto_1
    iget-object v4, v11, Lv/O;->o:LO/x;

    .line 49
    .line 50
    iget-object v5, v12, LO/x;->c:[LO/t;

    .line 51
    .line 52
    const/4 v6, 0x0

    .line 53
    if-eqz v4, :cond_6

    .line 54
    .line 55
    iget-object v7, v4, LO/x;->c:[LO/t;

    .line 56
    .line 57
    array-length v7, v7

    .line 58
    array-length v8, v5

    .line 59
    if-eq v7, v8, :cond_2

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_2
    move v7, v6

    .line 63
    :goto_2
    array-length v8, v5

    .line 64
    if-ge v7, v8, :cond_4

    .line 65
    .line 66
    invoke-virtual {v12, v4, v7}, LO/x;->a(LO/x;I)Z

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    if-nez v8, :cond_3

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_4
    if-ne v11, v2, :cond_5

    .line 77
    .line 78
    move v3, v6

    .line 79
    :cond_5
    iget-object v11, v11, Lv/O;->m:Lv/O;

    .line 80
    .line 81
    move-object v4, v14

    .line 82
    goto :goto_0

    .line 83
    :cond_6
    :goto_3
    const/4 v1, 0x4

    .line 84
    if-eqz v3, :cond_d

    .line 85
    .line 86
    iget-object v2, v0, Lv/J;->B:Lv/Q;

    .line 87
    .line 88
    iget-object v13, v2, Lv/Q;->i:Lv/O;

    .line 89
    .line 90
    invoke-virtual {v2, v13}, Lv/Q;->l(Lv/O;)Z

    .line 91
    .line 92
    .line 93
    move-result v17

    .line 94
    iget-object v2, v0, Lv/J;->j:[Lv/f;

    .line 95
    .line 96
    array-length v2, v2

    .line 97
    new-array v2, v2, [Z

    .line 98
    .line 99
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    iget-object v3, v0, Lv/J;->J:Lv/b0;

    .line 103
    .line 104
    iget-wide v3, v3, Lv/b0;->s:J

    .line 105
    .line 106
    move-object/from16 v18, v2

    .line 107
    .line 108
    move-wide v15, v3

    .line 109
    invoke-virtual/range {v13 .. v18}, Lv/O;->a(LO/x;JZ[Z)J

    .line 110
    .line 111
    .line 112
    move-result-wide v2

    .line 113
    iget-object v4, v0, Lv/J;->J:Lv/b0;

    .line 114
    .line 115
    iget v5, v4, Lv/b0;->e:I

    .line 116
    .line 117
    if-eq v5, v1, :cond_7

    .line 118
    .line 119
    iget-wide v4, v4, Lv/b0;->s:J

    .line 120
    .line 121
    cmp-long v4, v2, v4

    .line 122
    .line 123
    if-eqz v4, :cond_7

    .line 124
    .line 125
    move v8, v10

    .line 126
    goto :goto_4

    .line 127
    :cond_7
    move v8, v6

    .line 128
    :goto_4
    iget-object v4, v0, Lv/J;->J:Lv/b0;

    .line 129
    .line 130
    move v5, v1

    .line 131
    iget-object v1, v4, Lv/b0;->b:LL/C;

    .line 132
    .line 133
    iget-wide v11, v4, Lv/b0;->c:J

    .line 134
    .line 135
    iget-wide v14, v4, Lv/b0;->d:J

    .line 136
    .line 137
    const/4 v9, 0x5

    .line 138
    move-wide/from16 v19, v14

    .line 139
    .line 140
    move v14, v5

    .line 141
    move-wide v4, v11

    .line 142
    move v11, v6

    .line 143
    move-wide/from16 v6, v19

    .line 144
    .line 145
    invoke-virtual/range {v0 .. v9}, Lv/J;->o(LL/C;JJJZI)Lv/b0;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    iput-object v1, v0, Lv/J;->J:Lv/b0;

    .line 150
    .line 151
    if-eqz v8, :cond_8

    .line 152
    .line 153
    invoke-virtual {v0, v2, v3}, Lv/J;->H(J)V

    .line 154
    .line 155
    .line 156
    :cond_8
    iget-object v1, v0, Lv/J;->j:[Lv/f;

    .line 157
    .line 158
    array-length v1, v1

    .line 159
    new-array v1, v1, [Z

    .line 160
    .line 161
    move v6, v11

    .line 162
    :goto_5
    iget-object v2, v0, Lv/J;->j:[Lv/f;

    .line 163
    .line 164
    array-length v3, v2

    .line 165
    if-ge v6, v3, :cond_b

    .line 166
    .line 167
    aget-object v2, v2, v6

    .line 168
    .line 169
    invoke-static {v2}, Lv/J;->q(Lv/f;)Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    aput-boolean v3, v1, v6

    .line 174
    .line 175
    iget-object v4, v13, Lv/O;->c:[LL/c0;

    .line 176
    .line 177
    aget-object v4, v4, v6

    .line 178
    .line 179
    if-eqz v3, :cond_a

    .line 180
    .line 181
    iget-object v3, v2, Lv/f;->r:LL/c0;

    .line 182
    .line 183
    if-eq v4, v3, :cond_9

    .line 184
    .line 185
    invoke-virtual {v0, v6}, Lv/J;->c(I)V

    .line 186
    .line 187
    .line 188
    goto :goto_6

    .line 189
    :cond_9
    aget-boolean v3, v18, v6

    .line 190
    .line 191
    if-eqz v3, :cond_a

    .line 192
    .line 193
    iget-wide v3, v0, Lv/J;->Y:J

    .line 194
    .line 195
    iput-boolean v11, v2, Lv/f;->w:Z

    .line 196
    .line 197
    iput-wide v3, v2, Lv/f;->u:J

    .line 198
    .line 199
    iput-wide v3, v2, Lv/f;->v:J

    .line 200
    .line 201
    invoke-virtual {v2, v3, v4, v11}, Lv/f;->q(JZ)V

    .line 202
    .line 203
    .line 204
    :cond_a
    :goto_6
    add-int/lit8 v6, v6, 0x1

    .line 205
    .line 206
    goto :goto_5

    .line 207
    :cond_b
    iget-wide v2, v0, Lv/J;->Y:J

    .line 208
    .line 209
    invoke-virtual {v0, v1, v2, v3}, Lv/J;->e([ZJ)V

    .line 210
    .line 211
    .line 212
    :cond_c
    move v5, v14

    .line 213
    goto :goto_7

    .line 214
    :cond_d
    move v14, v1

    .line 215
    iget-object v1, v0, Lv/J;->B:Lv/Q;

    .line 216
    .line 217
    invoke-virtual {v1, v11}, Lv/Q;->l(Lv/O;)Z

    .line 218
    .line 219
    .line 220
    iget-boolean v1, v11, Lv/O;->e:Z

    .line 221
    .line 222
    if-eqz v1, :cond_c

    .line 223
    .line 224
    iget-object v1, v11, Lv/O;->g:Lv/P;

    .line 225
    .line 226
    iget-wide v1, v1, Lv/P;->b:J

    .line 227
    .line 228
    iget-wide v3, v0, Lv/J;->Y:J

    .line 229
    .line 230
    iget-wide v5, v11, Lv/O;->p:J

    .line 231
    .line 232
    sub-long/2addr v3, v5

    .line 233
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 234
    .line 235
    .line 236
    move-result-wide v1

    .line 237
    iget-object v3, v11, Lv/O;->j:[Lv/f;

    .line 238
    .line 239
    array-length v3, v3

    .line 240
    new-array v3, v3, [Z

    .line 241
    .line 242
    const/4 v15, 0x0

    .line 243
    move-object/from16 v16, v3

    .line 244
    .line 245
    move v5, v14

    .line 246
    move-wide v13, v1

    .line 247
    invoke-virtual/range {v11 .. v16}, Lv/O;->a(LO/x;JZ[Z)J

    .line 248
    .line 249
    .line 250
    :goto_7
    invoke-virtual {v0, v10}, Lv/J;->k(Z)V

    .line 251
    .line 252
    .line 253
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 254
    .line 255
    iget v1, v1, Lv/b0;->e:I

    .line 256
    .line 257
    if-eq v1, v5, :cond_e

    .line 258
    .line 259
    invoke-virtual {v0}, Lv/J;->t()V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v0}, Lv/J;->k0()V

    .line 263
    .line 264
    .line 265
    iget-object v1, v0, Lv/J;->r:Lr/s;

    .line 266
    .line 267
    const/4 v2, 0x2

    .line 268
    invoke-virtual {v1, v2}, Lr/s;->e(I)Z

    .line 269
    .line 270
    .line 271
    :cond_e
    :goto_8
    return-void
.end method

.method public final F(ZZZZ)V
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lv/J;->r:Lr/s;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-virtual {v0, v2}, Lr/s;->d(I)V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iput-object v2, v1, Lv/J;->c0:Lv/m;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x1

    .line 14
    invoke-virtual {v1, v3, v4}, Lv/J;->m0(ZZ)V

    .line 15
    .line 16
    .line 17
    iget-object v0, v1, Lv/J;->x:Lb1/g;

    .line 18
    .line 19
    iput-boolean v3, v0, Lb1/g;->k:Z

    .line 20
    .line 21
    iget-object v0, v0, Lb1/g;->l:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lv/i0;

    .line 24
    .line 25
    iget-boolean v5, v0, Lv/i0;->k:Z

    .line 26
    .line 27
    if-eqz v5, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Lv/i0;->e()J

    .line 30
    .line 31
    .line 32
    move-result-wide v5

    .line 33
    invoke-virtual {v0, v5, v6}, Lv/i0;->b(J)V

    .line 34
    .line 35
    .line 36
    iput-boolean v3, v0, Lv/i0;->k:Z

    .line 37
    .line 38
    :cond_0
    const-wide v5, 0xe8d4a51000L

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    iput-wide v5, v1, Lv/J;->Y:J

    .line 44
    .line 45
    move v5, v3

    .line 46
    :goto_0
    iget-object v6, v1, Lv/J;->j:[Lv/f;

    .line 47
    .line 48
    array-length v0, v6

    .line 49
    const-string v7, "ExoPlayerImplInternal"

    .line 50
    .line 51
    if-ge v5, v0, :cond_1

    .line 52
    .line 53
    :try_start_0
    invoke-virtual {v1, v5}, Lv/J;->c(I)V
    :try_end_0
    .catch Lv/m; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :catch_0
    move-exception v0

    .line 58
    goto :goto_1

    .line 59
    :catch_1
    move-exception v0

    .line 60
    :goto_1
    const-string v6, "Disable failed."

    .line 61
    .line 62
    invoke-static {v7, v6, v0}, Lr/k;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    if-eqz p1, :cond_3

    .line 69
    .line 70
    array-length v5, v6

    .line 71
    move v8, v3

    .line 72
    :goto_3
    if-ge v8, v5, :cond_3

    .line 73
    .line 74
    aget-object v0, v6, v8

    .line 75
    .line 76
    iget-object v9, v1, Lv/J;->k:Ljava/util/Set;

    .line 77
    .line 78
    invoke-interface {v9, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v9

    .line 82
    if-eqz v9, :cond_2

    .line 83
    .line 84
    :try_start_1
    invoke-virtual {v0}, Lv/f;->z()V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_2

    .line 85
    .line 86
    .line 87
    goto :goto_4

    .line 88
    :catch_2
    move-exception v0

    .line 89
    const-string v9, "Reset failed."

    .line 90
    .line 91
    invoke-static {v7, v9, v0}, Lr/k;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    :cond_2
    :goto_4
    add-int/lit8 v8, v8, 0x1

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_3
    iput v3, v1, Lv/J;->W:I

    .line 98
    .line 99
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 100
    .line 101
    iget-object v5, v0, Lv/b0;->b:LL/C;

    .line 102
    .line 103
    iget-wide v6, v0, Lv/b0;->s:J

    .line 104
    .line 105
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 106
    .line 107
    iget-object v0, v0, Lv/b0;->b:LL/C;

    .line 108
    .line 109
    invoke-virtual {v0}, LL/C;->b()Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-nez v0, :cond_5

    .line 114
    .line 115
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 116
    .line 117
    iget-object v8, v1, Lv/J;->v:Lo/M;

    .line 118
    .line 119
    iget-object v9, v0, Lv/b0;->b:LL/C;

    .line 120
    .line 121
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 122
    .line 123
    invoke-virtual {v0}, Lo/O;->p()Z

    .line 124
    .line 125
    .line 126
    move-result v10

    .line 127
    if-nez v10, :cond_5

    .line 128
    .line 129
    iget-object v9, v9, LL/C;->a:Ljava/lang/Object;

    .line 130
    .line 131
    invoke-virtual {v0, v9, v8}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iget-boolean v0, v0, Lo/M;->f:Z

    .line 136
    .line 137
    if-eqz v0, :cond_4

    .line 138
    .line 139
    goto :goto_5

    .line 140
    :cond_4
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 141
    .line 142
    iget-wide v8, v0, Lv/b0;->s:J

    .line 143
    .line 144
    goto :goto_6

    .line 145
    :cond_5
    :goto_5
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 146
    .line 147
    iget-wide v8, v0, Lv/b0;->c:J

    .line 148
    .line 149
    :goto_6
    if-eqz p2, :cond_6

    .line 150
    .line 151
    iput-object v2, v1, Lv/J;->X:Lv/I;

    .line 152
    .line 153
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 154
    .line 155
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 156
    .line 157
    invoke-virtual {v1, v0}, Lv/J;->g(Lo/O;)Landroid/util/Pair;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    iget-object v5, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v5, LL/C;

    .line 164
    .line 165
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v0, Ljava/lang/Long;

    .line 168
    .line 169
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 170
    .line 171
    .line 172
    move-result-wide v6

    .line 173
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 174
    .line 175
    iget-object v0, v0, Lv/b0;->b:LL/C;

    .line 176
    .line 177
    invoke-virtual {v5, v0}, LL/C;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    if-nez v0, :cond_6

    .line 187
    .line 188
    :goto_7
    move-wide v11, v6

    .line 189
    move-wide v9, v8

    .line 190
    goto :goto_8

    .line 191
    :cond_6
    move v4, v3

    .line 192
    goto :goto_7

    .line 193
    :goto_8
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    .line 194
    .line 195
    invoke-virtual {v0}, Lv/Q;->b()V

    .line 196
    .line 197
    .line 198
    iput-boolean v3, v1, Lv/J;->Q:Z

    .line 199
    .line 200
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 201
    .line 202
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 203
    .line 204
    if-eqz p3, :cond_9

    .line 205
    .line 206
    instance-of v6, v0, Lv/f0;

    .line 207
    .line 208
    if-eqz v6, :cond_9

    .line 209
    .line 210
    check-cast v0, Lv/f0;

    .line 211
    .line 212
    iget-object v6, v1, Lv/J;->C:Lv/a0;

    .line 213
    .line 214
    iget-object v6, v6, Lv/a0;->j:LL/f0;

    .line 215
    .line 216
    iget-object v7, v0, Lv/f0;->h:[Lo/O;

    .line 217
    .line 218
    array-length v8, v7

    .line 219
    new-array v8, v8, [Lo/O;

    .line 220
    .line 221
    move v13, v3

    .line 222
    :goto_9
    array-length v14, v7

    .line 223
    if-ge v13, v14, :cond_7

    .line 224
    .line 225
    new-instance v14, LL/j0;

    .line 226
    .line 227
    aget-object v15, v7, v13

    .line 228
    .line 229
    invoke-direct {v14, v15}, LL/j0;-><init>(Lo/O;)V

    .line 230
    .line 231
    .line 232
    aput-object v14, v8, v13

    .line 233
    .line 234
    add-int/lit8 v13, v13, 0x1

    .line 235
    .line 236
    goto :goto_9

    .line 237
    :cond_7
    new-instance v7, Lv/f0;

    .line 238
    .line 239
    iget-object v0, v0, Lv/f0;->i:[Ljava/lang/Object;

    .line 240
    .line 241
    invoke-direct {v7, v8, v0, v6}, Lv/f0;-><init>([Lo/O;[Ljava/lang/Object;LL/f0;)V

    .line 242
    .line 243
    .line 244
    iget v0, v5, LL/C;->b:I

    .line 245
    .line 246
    const/4 v6, -0x1

    .line 247
    if-eq v0, v6, :cond_8

    .line 248
    .line 249
    iget-object v0, v5, LL/C;->a:Ljava/lang/Object;

    .line 250
    .line 251
    iget-object v6, v1, Lv/J;->v:Lo/M;

    .line 252
    .line 253
    invoke-virtual {v7, v0, v6}, Lv/f0;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 254
    .line 255
    .line 256
    iget-object v0, v1, Lv/J;->v:Lo/M;

    .line 257
    .line 258
    iget v0, v0, Lo/M;->c:I

    .line 259
    .line 260
    iget-object v6, v1, Lv/J;->u:Lo/N;

    .line 261
    .line 262
    const-wide/16 v13, 0x0

    .line 263
    .line 264
    invoke-virtual {v7, v0, v6, v13, v14}, Lv/f0;->m(ILo/N;J)Lo/N;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v6}, Lo/N;->a()Z

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    if-eqz v0, :cond_8

    .line 272
    .line 273
    new-instance v0, LL/C;

    .line 274
    .line 275
    iget-object v6, v5, LL/C;->a:Ljava/lang/Object;

    .line 276
    .line 277
    iget-wide v13, v5, LL/C;->d:J

    .line 278
    .line 279
    invoke-direct {v0, v6, v13, v14}, LL/C;-><init>(Ljava/lang/Object;J)V

    .line 280
    .line 281
    .line 282
    move-object v8, v0

    .line 283
    goto :goto_b

    .line 284
    :cond_8
    :goto_a
    move-object v8, v5

    .line 285
    goto :goto_b

    .line 286
    :cond_9
    move-object v7, v0

    .line 287
    goto :goto_a

    .line 288
    :goto_b
    new-instance v6, Lv/b0;

    .line 289
    .line 290
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 291
    .line 292
    iget v13, v0, Lv/b0;->e:I

    .line 293
    .line 294
    if-eqz p4, :cond_a

    .line 295
    .line 296
    move-object v14, v2

    .line 297
    goto :goto_c

    .line 298
    :cond_a
    iget-object v5, v0, Lv/b0;->f:Lv/m;

    .line 299
    .line 300
    move-object v14, v5

    .line 301
    :goto_c
    if-eqz v4, :cond_b

    .line 302
    .line 303
    sget-object v5, LL/k0;->d:LL/k0;

    .line 304
    .line 305
    :goto_d
    move-object/from16 v16, v5

    .line 306
    .line 307
    goto :goto_e

    .line 308
    :cond_b
    iget-object v5, v0, Lv/b0;->h:LL/k0;

    .line 309
    .line 310
    goto :goto_d

    .line 311
    :goto_e
    if-eqz v4, :cond_c

    .line 312
    .line 313
    iget-object v5, v1, Lv/J;->o:LO/x;

    .line 314
    .line 315
    :goto_f
    move-object/from16 v17, v5

    .line 316
    .line 317
    goto :goto_10

    .line 318
    :cond_c
    iget-object v5, v0, Lv/b0;->i:LO/x;

    .line 319
    .line 320
    goto :goto_f

    .line 321
    :goto_10
    if-eqz v4, :cond_d

    .line 322
    .line 323
    sget-object v4, LS0/I;->k:LS0/G;

    .line 324
    .line 325
    sget-object v4, LS0/Z;->n:LS0/Z;

    .line 326
    .line 327
    :goto_11
    move-object/from16 v18, v4

    .line 328
    .line 329
    goto :goto_12

    .line 330
    :cond_d
    iget-object v4, v0, Lv/b0;->j:Ljava/util/List;

    .line 331
    .line 332
    goto :goto_11

    .line 333
    :goto_12
    iget-boolean v4, v0, Lv/b0;->l:Z

    .line 334
    .line 335
    iget v5, v0, Lv/b0;->m:I

    .line 336
    .line 337
    iget v15, v0, Lv/b0;->n:I

    .line 338
    .line 339
    iget-object v0, v0, Lv/b0;->o:Lo/F;

    .line 340
    .line 341
    const-wide/16 v30, 0x0

    .line 342
    .line 343
    const/16 v32, 0x0

    .line 344
    .line 345
    move/from16 v22, v15

    .line 346
    .line 347
    const/4 v15, 0x0

    .line 348
    const-wide/16 v26, 0x0

    .line 349
    .line 350
    move-object/from16 v19, v8

    .line 351
    .line 352
    move-wide/from16 v24, v11

    .line 353
    .line 354
    move-wide/from16 v28, v11

    .line 355
    .line 356
    move-object/from16 v23, v0

    .line 357
    .line 358
    move/from16 v20, v4

    .line 359
    .line 360
    move/from16 v21, v5

    .line 361
    .line 362
    invoke-direct/range {v6 .. v32}, Lv/b0;-><init>(Lo/O;LL/C;JJILv/m;ZLL/k0;LO/x;Ljava/util/List;LL/C;ZIILo/F;JJJJZ)V

    .line 363
    .line 364
    .line 365
    iput-object v6, v1, Lv/J;->J:Lv/b0;

    .line 366
    .line 367
    if-eqz p3, :cond_11

    .line 368
    .line 369
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    .line 370
    .line 371
    iget-object v4, v0, Lv/Q;->p:Ljava/util/ArrayList;

    .line 372
    .line 373
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 374
    .line 375
    .line 376
    move-result v4

    .line 377
    if-nez v4, :cond_f

    .line 378
    .line 379
    new-instance v4, Ljava/util/ArrayList;

    .line 380
    .line 381
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 382
    .line 383
    .line 384
    move v5, v3

    .line 385
    :goto_13
    iget-object v6, v0, Lv/Q;->p:Ljava/util/ArrayList;

    .line 386
    .line 387
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 388
    .line 389
    .line 390
    move-result v6

    .line 391
    if-ge v5, v6, :cond_e

    .line 392
    .line 393
    iget-object v6, v0, Lv/Q;->p:Ljava/util/ArrayList;

    .line 394
    .line 395
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v6

    .line 399
    check-cast v6, Lv/O;

    .line 400
    .line 401
    invoke-virtual {v6}, Lv/O;->i()V

    .line 402
    .line 403
    .line 404
    add-int/lit8 v5, v5, 0x1

    .line 405
    .line 406
    goto :goto_13

    .line 407
    :cond_e
    iput-object v4, v0, Lv/Q;->p:Ljava/util/ArrayList;

    .line 408
    .line 409
    iput-object v2, v0, Lv/Q;->l:Lv/O;

    .line 410
    .line 411
    invoke-virtual {v0}, Lv/Q;->j()V

    .line 412
    .line 413
    .line 414
    :cond_f
    iget-object v2, v1, Lv/J;->C:Lv/a0;

    .line 415
    .line 416
    iget-object v4, v2, Lv/a0;->f:Ljava/util/HashMap;

    .line 417
    .line 418
    invoke-virtual {v4}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 423
    .line 424
    .line 425
    move-result-object v5

    .line 426
    :goto_14
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 427
    .line 428
    .line 429
    move-result v0

    .line 430
    if-eqz v0, :cond_10

    .line 431
    .line 432
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    move-object v6, v0

    .line 437
    check-cast v6, Lv/Y;

    .line 438
    .line 439
    :try_start_2
    iget-object v0, v6, Lv/Y;->a:LL/a;

    .line 440
    .line 441
    iget-object v7, v6, Lv/Y;->b:Lv/T;

    .line 442
    .line 443
    invoke-virtual {v0, v7}, LL/a;->r(LL/D;)V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_3

    .line 444
    .line 445
    .line 446
    goto :goto_15

    .line 447
    :catch_3
    move-exception v0

    .line 448
    const-string v7, "MediaSourceList"

    .line 449
    .line 450
    const-string v8, "Failed to release child source."

    .line 451
    .line 452
    invoke-static {v7, v8, v0}, Lr/k;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 453
    .line 454
    .line 455
    :goto_15
    iget-object v0, v6, Lv/Y;->a:LL/a;

    .line 456
    .line 457
    iget-object v7, v6, Lv/Y;->c:Lv/X;

    .line 458
    .line 459
    invoke-virtual {v0, v7}, LL/a;->u(LL/I;)V

    .line 460
    .line 461
    .line 462
    iget-object v0, v6, Lv/Y;->a:LL/a;

    .line 463
    .line 464
    invoke-virtual {v0, v7}, LL/a;->t(LA/g;)V

    .line 465
    .line 466
    .line 467
    goto :goto_14

    .line 468
    :cond_10
    invoke-virtual {v4}, Ljava/util/HashMap;->clear()V

    .line 469
    .line 470
    .line 471
    iget-object v0, v2, Lv/a0;->g:Ljava/util/HashSet;

    .line 472
    .line 473
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 474
    .line 475
    .line 476
    iput-boolean v3, v2, Lv/a0;->k:Z

    .line 477
    .line 478
    :cond_11
    return-void
.end method

.method public final G()V
    .locals 1

    .line 1
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 2
    .line 3
    iget-object v0, v0, Lv/Q;->i:Lv/O;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lv/O;->g:Lv/P;

    .line 8
    .line 9
    iget-boolean v0, v0, Lv/P;->h:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Lv/J;->M:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    iput-boolean v0, p0, Lv/J;->N:Z

    .line 21
    .line 22
    return-void
.end method

.method public final H(J)V
    .locals 6

    .line 1
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 2
    .line 3
    iget-object v1, v0, Lv/Q;->i:Lv/O;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const-wide v1, 0xe8d4a51000L

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    :goto_0
    add-long/2addr p1, v1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-wide v1, v1, Lv/O;->p:J

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :goto_1
    iput-wide p1, p0, Lv/J;->Y:J

    .line 18
    .line 19
    iget-object v1, p0, Lv/J;->x:Lb1/g;

    .line 20
    .line 21
    iget-object v1, v1, Lb1/g;->l:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, Lv/i0;

    .line 24
    .line 25
    invoke-virtual {v1, p1, p2}, Lv/i0;->b(J)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lv/J;->j:[Lv/f;

    .line 29
    .line 30
    array-length p2, p1

    .line 31
    const/4 v1, 0x0

    .line 32
    move v2, v1

    .line 33
    :goto_2
    if-ge v2, p2, :cond_2

    .line 34
    .line 35
    aget-object v3, p1, v2

    .line 36
    .line 37
    invoke-static {v3}, Lv/J;->q(Lv/f;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_1

    .line 42
    .line 43
    iget-wide v4, p0, Lv/J;->Y:J

    .line 44
    .line 45
    iput-boolean v1, v3, Lv/f;->w:Z

    .line 46
    .line 47
    iput-wide v4, v3, Lv/f;->u:J

    .line 48
    .line 49
    iput-wide v4, v3, Lv/f;->v:J

    .line 50
    .line 51
    invoke-virtual {v3, v4, v5, v1}, Lv/f;->q(JZ)V

    .line 52
    .line 53
    .line 54
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    iget-object p1, v0, Lv/Q;->i:Lv/O;

    .line 58
    .line 59
    :goto_3
    if-eqz p1, :cond_5

    .line 60
    .line 61
    iget-object p2, p1, Lv/O;->o:LO/x;

    .line 62
    .line 63
    iget-object p2, p2, LO/x;->c:[LO/t;

    .line 64
    .line 65
    array-length v0, p2

    .line 66
    move v2, v1

    .line 67
    :goto_4
    if-ge v2, v0, :cond_4

    .line 68
    .line 69
    aget-object v3, p2, v2

    .line 70
    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    invoke-interface {v3}, LO/t;->r()V

    .line 74
    .line 75
    .line 76
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_4
    iget-object p1, p1, Lv/O;->m:Lv/O;

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_5
    return-void
.end method

.method public final I(Lo/O;Lo/O;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lo/O;->p()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Lo/O;->p()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p1, p0, Lv/J;->y:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    add-int/lit8 p2, p2, -0x1

    .line 21
    .line 22
    if-gez p2, :cond_1

    .line 23
    .line 24
    invoke-static {p1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, LB/z;->m(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    throw p1
.end method

.method public final L(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lv/J;->J:Lv/b0;

    .line 2
    .line 3
    iget v0, v0, Lv/b0;->e:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lv/J;->c0()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const-wide/16 v0, 0x3e8

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-wide v0, Lv/J;->f0:J

    .line 18
    .line 19
    :goto_0
    add-long/2addr p1, v0

    .line 20
    iget-object v0, p0, Lv/J;->r:Lr/s;

    .line 21
    .line 22
    iget-object v0, v0, Lr/s;->a:Landroid/os/Handler;

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->sendEmptyMessageAtTime(IJ)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final M(Z)V
    .locals 11

    .line 1
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 2
    .line 3
    iget-object v0, v0, Lv/Q;->i:Lv/O;

    .line 4
    .line 5
    iget-object v0, v0, Lv/O;->g:Lv/P;

    .line 6
    .line 7
    iget-object v2, v0, Lv/P;->a:LL/C;

    .line 8
    .line 9
    iget-object v0, p0, Lv/J;->J:Lv/b0;

    .line 10
    .line 11
    iget-wide v3, v0, Lv/b0;->s:J

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v1, p0

    .line 16
    invoke-virtual/range {v1 .. v6}, Lv/J;->O(LL/C;JZZ)J

    .line 17
    .line 18
    .line 19
    move-result-wide v3

    .line 20
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 21
    .line 22
    iget-wide v5, v0, Lv/b0;->s:J

    .line 23
    .line 24
    cmp-long v0, v3, v5

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 29
    .line 30
    iget-wide v5, v0, Lv/b0;->c:J

    .line 31
    .line 32
    iget-wide v7, v0, Lv/b0;->d:J

    .line 33
    .line 34
    const/4 v10, 0x5

    .line 35
    move v9, p1

    .line 36
    invoke-virtual/range {v1 .. v10}, Lv/J;->o(LL/C;JJJZI)Lv/b0;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, v1, Lv/J;->J:Lv/b0;

    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final N(Lv/I;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lv/J;->K:Lv/G;

    .line 4
    .line 5
    const/4 v9, 0x1

    .line 6
    invoke-virtual {v0, v9}, Lv/G;->c(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 10
    .line 11
    iget-object v2, v0, Lv/b0;->a:Lo/O;

    .line 12
    .line 13
    iget v5, v1, Lv/J;->R:I

    .line 14
    .line 15
    iget-boolean v6, v1, Lv/J;->S:Z

    .line 16
    .line 17
    iget-object v7, v1, Lv/J;->u:Lo/N;

    .line 18
    .line 19
    iget-object v8, v1, Lv/J;->v:Lo/M;

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    move-object/from16 v3, p1

    .line 23
    .line 24
    invoke-static/range {v2 .. v8}, Lv/J;->J(Lo/O;Lv/I;ZIZLo/N;Lo/M;)Landroid/util/Pair;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    iget-object v2, v1, Lv/J;->J:Lv/b0;

    .line 37
    .line 38
    iget-object v2, v2, Lv/b0;->a:Lo/O;

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lv/J;->g(Lo/O;)Landroid/util/Pair;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    iget-object v10, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v10, LL/C;

    .line 47
    .line 48
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v2, Ljava/lang/Long;

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 53
    .line 54
    .line 55
    move-result-wide v11

    .line 56
    iget-object v2, v1, Lv/J;->J:Lv/b0;

    .line 57
    .line 58
    iget-object v2, v2, Lv/b0;->a:Lo/O;

    .line 59
    .line 60
    invoke-virtual {v2}, Lo/O;->p()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    xor-int/2addr v2, v9

    .line 65
    move-wide v5, v6

    .line 66
    :goto_0
    const-wide/16 v15, 0x0

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_0
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 70
    .line 71
    iget-object v10, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v10, Ljava/lang/Long;

    .line 74
    .line 75
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 76
    .line 77
    .line 78
    move-result-wide v11

    .line 79
    iget-wide v13, v3, Lv/I;->c:J

    .line 80
    .line 81
    cmp-long v10, v13, v6

    .line 82
    .line 83
    if-nez v10, :cond_1

    .line 84
    .line 85
    move-wide v13, v6

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    move-wide v13, v11

    .line 88
    :goto_1
    iget-object v10, v1, Lv/J;->B:Lv/Q;

    .line 89
    .line 90
    iget-object v15, v1, Lv/J;->J:Lv/b0;

    .line 91
    .line 92
    iget-object v15, v15, Lv/b0;->a:Lo/O;

    .line 93
    .line 94
    invoke-virtual {v10, v15, v2, v11, v12}, Lv/Q;->n(Lo/O;Ljava/lang/Object;J)LL/C;

    .line 95
    .line 96
    .line 97
    move-result-object v10

    .line 98
    invoke-virtual {v10}, LL/C;->b()Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_3

    .line 103
    .line 104
    iget-object v2, v1, Lv/J;->J:Lv/b0;

    .line 105
    .line 106
    iget-object v2, v2, Lv/b0;->a:Lo/O;

    .line 107
    .line 108
    iget-object v6, v10, LL/C;->a:Ljava/lang/Object;

    .line 109
    .line 110
    iget-object v7, v1, Lv/J;->v:Lo/M;

    .line 111
    .line 112
    invoke-virtual {v2, v6, v7}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 113
    .line 114
    .line 115
    iget-object v2, v1, Lv/J;->v:Lo/M;

    .line 116
    .line 117
    iget v6, v10, LL/C;->b:I

    .line 118
    .line 119
    invoke-virtual {v2, v6}, Lo/M;->e(I)I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    iget v6, v10, LL/C;->c:I

    .line 124
    .line 125
    if-ne v2, v6, :cond_2

    .line 126
    .line 127
    iget-object v2, v1, Lv/J;->v:Lo/M;

    .line 128
    .line 129
    iget-object v2, v2, Lo/M;->g:Lo/b;

    .line 130
    .line 131
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    :cond_2
    move v2, v9

    .line 135
    move-wide v5, v13

    .line 136
    const-wide/16 v11, 0x0

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_3
    const-wide/16 v15, 0x0

    .line 140
    .line 141
    iget-wide v4, v3, Lv/I;->c:J

    .line 142
    .line 143
    cmp-long v2, v4, v6

    .line 144
    .line 145
    if-nez v2, :cond_4

    .line 146
    .line 147
    move v2, v9

    .line 148
    goto :goto_2

    .line 149
    :cond_4
    move v2, v8

    .line 150
    :goto_2
    move-wide v5, v13

    .line 151
    :goto_3
    :try_start_0
    iget-object v4, v1, Lv/J;->J:Lv/b0;

    .line 152
    .line 153
    iget-object v4, v4, Lv/b0;->a:Lo/O;

    .line 154
    .line 155
    invoke-virtual {v4}, Lo/O;->p()Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    if-eqz v4, :cond_5

    .line 160
    .line 161
    iput-object v3, v1, Lv/J;->X:Lv/I;

    .line 162
    .line 163
    goto :goto_6

    .line 164
    :catchall_0
    move-exception v0

    .line 165
    move v9, v2

    .line 166
    :goto_4
    move-object v2, v10

    .line 167
    :goto_5
    move-wide v3, v11

    .line 168
    goto/16 :goto_12

    .line 169
    .line 170
    :cond_5
    const/4 v3, 0x4

    .line 171
    if-nez v0, :cond_7

    .line 172
    .line 173
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 174
    .line 175
    iget v0, v0, Lv/b0;->e:I

    .line 176
    .line 177
    if-eq v0, v9, :cond_6

    .line 178
    .line 179
    invoke-virtual {v1, v3}, Lv/J;->b0(I)V

    .line 180
    .line 181
    .line 182
    :cond_6
    invoke-virtual {v1, v8, v9, v8, v9}, Lv/J;->F(ZZZZ)V

    .line 183
    .line 184
    .line 185
    :goto_6
    move v9, v2

    .line 186
    move-object v2, v10

    .line 187
    move-wide v3, v11

    .line 188
    goto/16 :goto_f

    .line 189
    .line 190
    :cond_7
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 191
    .line 192
    iget-object v0, v0, Lv/b0;->b:LL/C;

    .line 193
    .line 194
    invoke-virtual {v10, v0}, LL/C;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 198
    if-eqz v0, :cond_b

    .line 199
    .line 200
    :try_start_1
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    .line 201
    .line 202
    iget-object v0, v0, Lv/Q;->i:Lv/O;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 203
    .line 204
    if-eqz v0, :cond_8

    .line 205
    .line 206
    :try_start_2
    iget-boolean v4, v0, Lv/O;->e:Z

    .line 207
    .line 208
    if-eqz v4, :cond_8

    .line 209
    .line 210
    cmp-long v4, v11, v15

    .line 211
    .line 212
    if-eqz v4, :cond_8

    .line 213
    .line 214
    iget-object v0, v0, Lv/O;->a:Ljava/lang/Object;

    .line 215
    .line 216
    iget-object v4, v1, Lv/J;->I:Lv/h0;

    .line 217
    .line 218
    invoke-interface {v0, v11, v12, v4}, LL/A;->b(JLv/h0;)J

    .line 219
    .line 220
    .line 221
    move-result-wide v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 222
    goto :goto_7

    .line 223
    :cond_8
    move-wide v13, v11

    .line 224
    :goto_7
    :try_start_3
    invoke-static {v13, v14}, Lr/w;->V(J)J

    .line 225
    .line 226
    .line 227
    move-result-wide v15

    .line 228
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 229
    .line 230
    iget-wide v8, v0, Lv/b0;->s:J

    .line 231
    .line 232
    invoke-static {v8, v9}, Lr/w;->V(J)J

    .line 233
    .line 234
    .line 235
    move-result-wide v8

    .line 236
    cmp-long v0, v15, v8

    .line 237
    .line 238
    if-nez v0, :cond_9

    .line 239
    .line 240
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 241
    .line 242
    iget v4, v0, Lv/b0;->e:I

    .line 243
    .line 244
    const/4 v8, 0x2

    .line 245
    if-eq v4, v8, :cond_a

    .line 246
    .line 247
    const/4 v8, 0x3

    .line 248
    if-ne v4, v8, :cond_9

    .line 249
    .line 250
    goto :goto_8

    .line 251
    :cond_9
    move v9, v2

    .line 252
    move-wide v15, v5

    .line 253
    move-object v2, v10

    .line 254
    goto :goto_a

    .line 255
    :cond_a
    :goto_8
    iget-wide v3, v0, Lv/b0;->s:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 256
    .line 257
    move v9, v2

    .line 258
    move-object v2, v10

    .line 259
    const/4 v10, 0x2

    .line 260
    move-wide v7, v3

    .line 261
    :goto_9
    invoke-virtual/range {v1 .. v10}, Lv/J;->o(LL/C;JJJZI)Lv/b0;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    iput-object v0, v1, Lv/J;->J:Lv/b0;

    .line 266
    .line 267
    return-void

    .line 268
    :catchall_1
    move-exception v0

    .line 269
    move v9, v2

    .line 270
    move-wide v15, v5

    .line 271
    goto :goto_4

    .line 272
    :cond_b
    move v9, v2

    .line 273
    move-wide v15, v5

    .line 274
    move-object v2, v10

    .line 275
    move-wide v13, v11

    .line 276
    :goto_a
    :try_start_4
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 277
    .line 278
    iget v0, v0, Lv/b0;->e:I

    .line 279
    .line 280
    if-ne v0, v3, :cond_c

    .line 281
    .line 282
    const/4 v6, 0x1

    .line 283
    goto :goto_b

    .line 284
    :cond_c
    const/4 v6, 0x0

    .line 285
    :goto_b
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    .line 286
    .line 287
    iget-object v3, v0, Lv/Q;->i:Lv/O;

    .line 288
    .line 289
    iget-object v0, v0, Lv/Q;->j:Lv/O;

    .line 290
    .line 291
    if-eq v3, v0, :cond_d

    .line 292
    .line 293
    const/4 v5, 0x1

    .line 294
    :goto_c
    move-wide v3, v13

    .line 295
    goto :goto_d

    .line 296
    :cond_d
    const/4 v5, 0x0

    .line 297
    goto :goto_c

    .line 298
    :goto_d
    invoke-virtual/range {v1 .. v6}, Lv/J;->O(LL/C;JZZ)J

    .line 299
    .line 300
    .line 301
    move-result-wide v13
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 302
    cmp-long v0, v11, v13

    .line 303
    .line 304
    if-eqz v0, :cond_e

    .line 305
    .line 306
    const/16 v17, 0x1

    .line 307
    .line 308
    goto :goto_e

    .line 309
    :cond_e
    const/16 v17, 0x0

    .line 310
    .line 311
    :goto_e
    or-int v9, v9, v17

    .line 312
    .line 313
    :try_start_5
    iget-object v0, v1, Lv/J;->J:Lv/b0;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 314
    .line 315
    move-object v3, v2

    .line 316
    :try_start_6
    iget-object v2, v0, Lv/b0;->a:Lo/O;

    .line 317
    .line 318
    iget-object v5, v0, Lv/b0;->b:LL/C;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 319
    .line 320
    const/4 v8, 0x1

    .line 321
    move-object v4, v2

    .line 322
    move-wide v6, v15

    .line 323
    :try_start_7
    invoke-virtual/range {v1 .. v8}, Lv/J;->l0(Lo/O;LL/C;Lo/O;LL/C;JZ)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 324
    .line 325
    .line 326
    move-object v2, v3

    .line 327
    move-wide v5, v6

    .line 328
    move-wide v3, v13

    .line 329
    :goto_f
    const/4 v10, 0x2

    .line 330
    move-wide v7, v3

    .line 331
    move-object/from16 v1, p0

    .line 332
    .line 333
    goto :goto_9

    .line 334
    :catchall_2
    move-exception v0

    .line 335
    move-object v2, v3

    .line 336
    move-wide v5, v6

    .line 337
    :goto_10
    move-wide v3, v13

    .line 338
    goto :goto_12

    .line 339
    :catchall_3
    move-exception v0

    .line 340
    move-object v2, v3

    .line 341
    :goto_11
    move-wide v5, v15

    .line 342
    goto :goto_10

    .line 343
    :catchall_4
    move-exception v0

    .line 344
    goto :goto_11

    .line 345
    :catchall_5
    move-exception v0

    .line 346
    move-wide v5, v15

    .line 347
    goto/16 :goto_5

    .line 348
    .line 349
    :goto_12
    const/4 v10, 0x2

    .line 350
    move-wide v7, v3

    .line 351
    invoke-virtual/range {v1 .. v10}, Lv/J;->o(LL/C;JJJZI)Lv/b0;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    iput-object v2, v1, Lv/J;->J:Lv/b0;

    .line 356
    .line 357
    throw v0
.end method

.method public final O(LL/C;JZZ)J
    .locals 8

    .line 1
    invoke-virtual {p0}, Lv/J;->g0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v1, v0}, Lv/J;->m0(ZZ)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    if-nez p5, :cond_0

    .line 11
    .line 12
    iget-object p5, p0, Lv/J;->J:Lv/b0;

    .line 13
    .line 14
    iget p5, p5, Lv/b0;->e:I

    .line 15
    .line 16
    const/4 v2, 0x3

    .line 17
    if-ne p5, v2, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0, v0}, Lv/J;->b0(I)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object p5, p0, Lv/J;->B:Lv/Q;

    .line 23
    .line 24
    iget-object v2, p5, Lv/Q;->i:Lv/O;

    .line 25
    .line 26
    move-object v3, v2

    .line 27
    :goto_0
    if-eqz v3, :cond_3

    .line 28
    .line 29
    iget-object v4, v3, Lv/O;->g:Lv/P;

    .line 30
    .line 31
    iget-object v4, v4, Lv/P;->a:LL/C;

    .line 32
    .line 33
    invoke-virtual {p1, v4}, LL/C;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    iget-object v3, v3, Lv/O;->m:Lv/O;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    :goto_1
    if-nez p4, :cond_4

    .line 44
    .line 45
    if-ne v2, v3, :cond_4

    .line 46
    .line 47
    if-eqz v3, :cond_7

    .line 48
    .line 49
    iget-wide v4, v3, Lv/O;->p:J

    .line 50
    .line 51
    add-long/2addr v4, p2

    .line 52
    const-wide/16 v6, 0x0

    .line 53
    .line 54
    cmp-long p1, v4, v6

    .line 55
    .line 56
    if-gez p1, :cond_7

    .line 57
    .line 58
    :cond_4
    move p1, v1

    .line 59
    :goto_2
    iget-object p4, p0, Lv/J;->j:[Lv/f;

    .line 60
    .line 61
    array-length v2, p4

    .line 62
    if-ge p1, v2, :cond_5

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Lv/J;->c(I)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 p1, p1, 0x1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_5
    if-eqz v3, :cond_7

    .line 71
    .line 72
    :goto_3
    iget-object p1, p5, Lv/Q;->i:Lv/O;

    .line 73
    .line 74
    if-eq p1, v3, :cond_6

    .line 75
    .line 76
    invoke-virtual {p5}, Lv/Q;->a()Lv/O;

    .line 77
    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_6
    invoke-virtual {p5, v3}, Lv/Q;->l(Lv/O;)Z

    .line 81
    .line 82
    .line 83
    const-wide v4, 0xe8d4a51000L

    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    iput-wide v4, v3, Lv/O;->p:J

    .line 89
    .line 90
    array-length p1, p4

    .line 91
    new-array p1, p1, [Z

    .line 92
    .line 93
    iget-object p4, p5, Lv/Q;->j:Lv/O;

    .line 94
    .line 95
    invoke-virtual {p4}, Lv/O;->e()J

    .line 96
    .line 97
    .line 98
    move-result-wide v4

    .line 99
    invoke-virtual {p0, p1, v4, v5}, Lv/J;->e([ZJ)V

    .line 100
    .line 101
    .line 102
    :cond_7
    if-eqz v3, :cond_a

    .line 103
    .line 104
    iget-object p1, v3, Lv/O;->a:Ljava/lang/Object;

    .line 105
    .line 106
    invoke-virtual {p5, v3}, Lv/Q;->l(Lv/O;)Z

    .line 107
    .line 108
    .line 109
    iget-boolean p4, v3, Lv/O;->e:Z

    .line 110
    .line 111
    if-nez p4, :cond_8

    .line 112
    .line 113
    iget-object p1, v3, Lv/O;->g:Lv/P;

    .line 114
    .line 115
    invoke-virtual {p1, p2, p3}, Lv/P;->b(J)Lv/P;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    iput-object p1, v3, Lv/O;->g:Lv/P;

    .line 120
    .line 121
    goto :goto_4

    .line 122
    :cond_8
    iget-boolean p4, v3, Lv/O;->f:Z

    .line 123
    .line 124
    if-eqz p4, :cond_9

    .line 125
    .line 126
    invoke-interface {p1, p2, p3}, LL/A;->t(J)J

    .line 127
    .line 128
    .line 129
    move-result-wide p2

    .line 130
    iget-wide p4, p0, Lv/J;->w:J

    .line 131
    .line 132
    sub-long p4, p2, p4

    .line 133
    .line 134
    invoke-interface {p1, p4, p5}, LL/A;->u(J)V

    .line 135
    .line 136
    .line 137
    :cond_9
    :goto_4
    invoke-virtual {p0, p2, p3}, Lv/J;->H(J)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Lv/J;->t()V

    .line 141
    .line 142
    .line 143
    goto :goto_5

    .line 144
    :cond_a
    invoke-virtual {p5}, Lv/Q;->b()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0, p2, p3}, Lv/J;->H(J)V

    .line 148
    .line 149
    .line 150
    :goto_5
    invoke-virtual {p0, v1}, Lv/J;->k(Z)V

    .line 151
    .line 152
    .line 153
    iget-object p1, p0, Lv/J;->r:Lr/s;

    .line 154
    .line 155
    invoke-virtual {p1, v0}, Lr/s;->e(I)Z

    .line 156
    .line 157
    .line 158
    return-wide p2
.end method

.method public final P(Lv/e0;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lv/J;->r:Lr/s;

    .line 2
    .line 3
    iget-object v1, p1, Lv/e0;->f:Landroid/os/Looper;

    .line 4
    .line 5
    iget-object v2, p0, Lv/J;->t:Landroid/os/Looper;

    .line 6
    .line 7
    if-ne v1, v2, :cond_2

    .line 8
    .line 9
    monitor-enter p1

    .line 10
    monitor-exit p1

    .line 11
    const/4 v1, 0x1

    .line 12
    :try_start_0
    iget-object v2, p1, Lv/e0;->a:Lv/d0;

    .line 13
    .line 14
    iget v3, p1, Lv/e0;->d:I

    .line 15
    .line 16
    iget-object v4, p1, Lv/e0;->e:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-interface {v2, v3, v4}, Lv/d0;->b(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v1}, Lv/e0;->b(Z)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lv/J;->J:Lv/b0;

    .line 25
    .line 26
    iget p1, p1, Lv/b0;->e:I

    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    const/4 v2, 0x2

    .line 30
    if-eq p1, v1, :cond_1

    .line 31
    .line 32
    if-ne p1, v2, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void

    .line 36
    :cond_1
    :goto_0
    invoke-virtual {v0, v2}, Lr/s;->e(I)Z

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    invoke-virtual {p1, v1}, Lv/e0;->b(Z)V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :cond_2
    const/16 v1, 0xf

    .line 46
    .line 47
    invoke-virtual {v0, v1, p1}, Lr/s;->a(ILjava/lang/Object;)Lr/r;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Lr/r;->b()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final Q(Lv/e0;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lv/e0;->f:Landroid/os/Looper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const-string v0, "TAG"

    .line 14
    .line 15
    const-string v1, "Trying to send message on a dead thread."

    .line 16
    .line 17
    invoke-static {v0, v1}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Lv/e0;->b(Z)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    iget-object v2, p0, Lv/J;->z:Lr/q;

    .line 27
    .line 28
    invoke-virtual {v2, v0, v1}, Lr/q;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Lr/s;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, LB/r;

    .line 33
    .line 34
    invoke-direct {v1, p0, p1}, LB/r;-><init>(Lv/J;Lv/e0;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lr/s;->c(Ljava/lang/Runnable;)Z

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final S(ZLjava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lv/J;->T:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iput-boolean p1, p0, Lv/J;->T:Z

    .line 6
    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lv/J;->j:[Lv/f;

    .line 10
    .line 11
    array-length v0, p1

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_1

    .line 14
    .line 15
    aget-object v2, p1, v1

    .line 16
    .line 17
    invoke-static {v2}, Lv/J;->q(Lv/f;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    iget-object v3, p0, Lv/J;->k:Ljava/util/Set;

    .line 24
    .line 25
    invoke-interface {v3, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2}, Lv/f;->z()V

    .line 32
    .line 33
    .line 34
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    if-eqz p2, :cond_2

    .line 38
    .line 39
    monitor-enter p0

    .line 40
    const/4 p1, 0x1

    .line 41
    :try_start_0
    invoke-virtual {p2, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 45
    .line 46
    .line 47
    monitor-exit p0

    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    throw p1

    .line 52
    :cond_2
    return-void
.end method

.method public final T(Lv/F;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lv/J;->K:Lv/G;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lv/G;->c(I)V

    .line 5
    .line 6
    .line 7
    iget v0, p1, Lv/F;->c:I

    .line 8
    .line 9
    iget-object v1, p1, Lv/F;->b:LL/f0;

    .line 10
    .line 11
    iget-object v2, p1, Lv/F;->a:Ljava/util/ArrayList;

    .line 12
    .line 13
    const/4 v3, -0x1

    .line 14
    if-eq v0, v3, :cond_0

    .line 15
    .line 16
    new-instance v0, Lv/I;

    .line 17
    .line 18
    new-instance v3, Lv/f0;

    .line 19
    .line 20
    invoke-direct {v3, v2, v1}, Lv/f0;-><init>(Ljava/util/ArrayList;LL/f0;)V

    .line 21
    .line 22
    .line 23
    iget v4, p1, Lv/F;->c:I

    .line 24
    .line 25
    iget-wide v5, p1, Lv/F;->d:J

    .line 26
    .line 27
    invoke-direct {v0, v3, v4, v5, v6}, Lv/I;-><init>(Lo/O;IJ)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lv/J;->X:Lv/I;

    .line 31
    .line 32
    :cond_0
    iget-object p1, p0, Lv/J;->C:Lv/a0;

    .line 33
    .line 34
    iget-object v0, p1, Lv/a0;->b:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-virtual {p1, v4, v3}, Lv/a0;->g(II)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-virtual {p1, v0, v2, v1}, Lv/a0;->a(ILjava/util/ArrayList;LL/f0;)Lo/O;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p0, p1, v4}, Lv/J;->l(Lo/O;Z)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final U(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lv/J;->M:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lv/J;->G()V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lv/J;->N:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lv/J;->B:Lv/Q;

    .line 11
    .line 12
    iget-object v0, p1, Lv/Q;->j:Lv/O;

    .line 13
    .line 14
    iget-object p1, p1, Lv/Q;->i:Lv/O;

    .line 15
    .line 16
    if-eq v0, p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    invoke-virtual {p0, p1}, Lv/J;->M(Z)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {p0, p1}, Lv/J;->k(Z)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final V(ZIZI)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv/J;->K:Lv/G;

    .line 2
    .line 3
    invoke-virtual {v0, p3}, Lv/G;->c(I)V

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, Lv/J;->J:Lv/b0;

    .line 7
    .line 8
    invoke-virtual {p3, p4, p2, p1}, Lv/b0;->d(IIZ)Lv/b0;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    iput-object p2, p0, Lv/J;->J:Lv/b0;

    .line 13
    .line 14
    const/4 p2, 0x0

    .line 15
    invoke-virtual {p0, p2, p2}, Lv/J;->m0(ZZ)V

    .line 16
    .line 17
    .line 18
    iget-object p3, p0, Lv/J;->B:Lv/Q;

    .line 19
    .line 20
    iget-object p3, p3, Lv/Q;->i:Lv/O;

    .line 21
    .line 22
    :goto_0
    if-eqz p3, :cond_2

    .line 23
    .line 24
    iget-object p4, p3, Lv/O;->o:LO/x;

    .line 25
    .line 26
    iget-object p4, p4, LO/x;->c:[LO/t;

    .line 27
    .line 28
    array-length v0, p4

    .line 29
    move v1, p2

    .line 30
    :goto_1
    if-ge v1, v0, :cond_1

    .line 31
    .line 32
    aget-object v2, p4, v1

    .line 33
    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    invoke-interface {v2, p1}, LO/t;->b(Z)V

    .line 37
    .line 38
    .line 39
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    iget-object p3, p3, Lv/O;->m:Lv/O;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-virtual {p0}, Lv/J;->c0()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_3

    .line 50
    .line 51
    invoke-virtual {p0}, Lv/J;->g0()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lv/J;->k0()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    iget-object p1, p0, Lv/J;->J:Lv/b0;

    .line 59
    .line 60
    iget p1, p1, Lv/b0;->e:I

    .line 61
    .line 62
    const/4 p2, 0x3

    .line 63
    iget-object p3, p0, Lv/J;->r:Lr/s;

    .line 64
    .line 65
    const/4 p4, 0x2

    .line 66
    if-ne p1, p2, :cond_4

    .line 67
    .line 68
    iget-object p1, p0, Lv/J;->x:Lb1/g;

    .line 69
    .line 70
    const/4 p2, 0x1

    .line 71
    iput-boolean p2, p1, Lb1/g;->k:Z

    .line 72
    .line 73
    iget-object p1, p1, Lb1/g;->l:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p1, Lv/i0;

    .line 76
    .line 77
    invoke-virtual {p1}, Lv/i0;->f()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Lv/J;->e0()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p3, p4}, Lr/s;->e(I)Z

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_4
    if-ne p1, p4, :cond_5

    .line 88
    .line 89
    invoke-virtual {p3, p4}, Lr/s;->e(I)Z

    .line 90
    .line 91
    .line 92
    :cond_5
    return-void
.end method

.method public final W(Lo/F;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lv/J;->r:Lr/s;

    .line 2
    .line 3
    const/16 v1, 0x10

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lr/s;->d(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lv/J;->x:Lb1/g;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lb1/g;->c(Lo/F;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lb1/g;->d()Lo/F;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x1

    .line 18
    iget v1, p1, Lo/F;->a:F

    .line 19
    .line 20
    invoke-virtual {p0, p1, v1, v0, v0}, Lv/J;->n(Lo/F;FZZ)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final X(Lv/o;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lv/J;->e0:Lv/o;

    .line 2
    .line 3
    iget-object v0, p0, Lv/J;->J:Lv/b0;

    .line 4
    .line 5
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 6
    .line 7
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object p1, v0, Lv/Q;->p:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    new-instance p1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    :goto_0
    iget-object v2, v0, Lv/Q;->p:Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-ge v1, v2, :cond_0

    .line 36
    .line 37
    iget-object v2, v0, Lv/Q;->p:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lv/O;

    .line 44
    .line 45
    invoke-virtual {v2}, Lv/O;->i()V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iput-object p1, v0, Lv/Q;->p:Ljava/util/ArrayList;

    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    iput-object p1, v0, Lv/Q;->l:Lv/O;

    .line 55
    .line 56
    invoke-virtual {v0}, Lv/Q;->j()V

    .line 57
    .line 58
    .line 59
    :cond_1
    return-void
.end method

.method public final Y(I)V
    .locals 2

    .line 1
    iput p1, p0, Lv/J;->R:I

    .line 2
    .line 3
    iget-object v0, p0, Lv/J;->J:Lv/b0;

    .line 4
    .line 5
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 6
    .line 7
    iget-object v1, p0, Lv/J;->B:Lv/Q;

    .line 8
    .line 9
    iput p1, v1, Lv/Q;->g:I

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lv/Q;->p(Lo/O;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-virtual {p0, p1}, Lv/J;->M(Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    invoke-virtual {p0, p1}, Lv/J;->k(Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final Z(Z)V
    .locals 2

    .line 1
    iput-boolean p1, p0, Lv/J;->S:Z

    .line 2
    .line 3
    iget-object v0, p0, Lv/J;->J:Lv/b0;

    .line 4
    .line 5
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 6
    .line 7
    iget-object v1, p0, Lv/J;->B:Lv/Q;

    .line 8
    .line 9
    iput-boolean p1, v1, Lv/Q;->h:Z

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lv/Q;->p(Lo/O;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-virtual {p0, p1}, Lv/J;->M(Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    invoke-virtual {p0, p1}, Lv/J;->k(Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final a(LL/A;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lv/J;->r:Lr/s;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lr/s;->a(ILjava/lang/Object;)Lr/r;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lr/r;->b()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final a0(LL/f0;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lv/J;->K:Lv/G;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lv/G;->c(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lv/J;->C:Lv/a0;

    .line 8
    .line 9
    iget-object v1, v0, Lv/a0;->b:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v2, p1, LL/f0;->b:[I

    .line 16
    .line 17
    array-length v2, v2

    .line 18
    if-eq v2, v1, :cond_0

    .line 19
    .line 20
    new-instance v2, LL/f0;

    .line 21
    .line 22
    new-instance v3, Ljava/util/Random;

    .line 23
    .line 24
    iget-object p1, p1, LL/f0;->a:Ljava/util/Random;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/util/Random;->nextLong()J

    .line 27
    .line 28
    .line 29
    move-result-wide v4

    .line 30
    invoke-direct {v3, v4, v5}, Ljava/util/Random;-><init>(J)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v2, v3}, LL/f0;-><init>(Ljava/util/Random;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v1}, LL/f0;->a(I)LL/f0;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_0
    iput-object p1, v0, Lv/a0;->j:LL/f0;

    .line 41
    .line 42
    invoke-virtual {v0}, Lv/a0;->b()Lo/O;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p0, p1, v0}, Lv/J;->l(Lo/O;Z)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final b(Lv/F;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lv/J;->K:Lv/G;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lv/G;->c(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iget-object v1, p0, Lv/J;->C:Lv/a0;

    .line 9
    .line 10
    if-ne p2, v0, :cond_0

    .line 11
    .line 12
    iget-object p2, v1, Lv/a0;->b:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    :cond_0
    iget-object v0, p1, Lv/F;->a:Ljava/util/ArrayList;

    .line 19
    .line 20
    iget-object p1, p1, Lv/F;->b:LL/f0;

    .line 21
    .line 22
    invoke-virtual {v1, p2, v0, p1}, Lv/a0;->a(ILjava/util/ArrayList;LL/f0;)Lo/O;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 p2, 0x0

    .line 27
    invoke-virtual {p0, p1, p2}, Lv/J;->l(Lo/O;Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final b0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv/J;->J:Lv/b0;

    .line 2
    .line 3
    iget v1, v0, Lv/b0;->e:I

    .line 4
    .line 5
    if-eq v1, p1, :cond_1

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq p1, v1, :cond_0

    .line 9
    .line 10
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    iput-wide v1, p0, Lv/J;->d0:J

    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lv/b0;->g(I)Lv/b0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lv/J;->J:Lv/b0;

    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final c(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lv/J;->j:[Lv/f;

    .line 2
    .line 3
    aget-object v0, v0, p1

    .line 4
    .line 5
    invoke-static {v0}, Lv/J;->q(Lv/f;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p0, p1, v1}, Lv/J;->x(IZ)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lv/J;->x:Lb1/g;

    .line 17
    .line 18
    iget-object v2, p1, Lb1/g;->n:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Lv/f;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x1

    .line 24
    if-ne v0, v2, :cond_1

    .line 25
    .line 26
    iput-object v3, p1, Lb1/g;->o:Ljava/lang/Object;

    .line 27
    .line 28
    iput-object v3, p1, Lb1/g;->n:Ljava/lang/Object;

    .line 29
    .line 30
    iput-boolean v4, p1, Lb1/g;->j:Z

    .line 31
    .line 32
    :cond_1
    iget p1, v0, Lv/f;->q:I

    .line 33
    .line 34
    const/4 v2, 0x2

    .line 35
    if-ne p1, v2, :cond_3

    .line 36
    .line 37
    if-ne p1, v2, :cond_2

    .line 38
    .line 39
    move p1, v4

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    move p1, v1

    .line 42
    :goto_0
    invoke-static {p1}, Lr/k;->g(Z)V

    .line 43
    .line 44
    .line 45
    iput v4, v0, Lv/f;->q:I

    .line 46
    .line 47
    invoke-virtual {v0}, Lv/f;->u()V

    .line 48
    .line 49
    .line 50
    :cond_3
    iget p1, v0, Lv/f;->q:I

    .line 51
    .line 52
    if-ne p1, v4, :cond_4

    .line 53
    .line 54
    move p1, v4

    .line 55
    goto :goto_1

    .line 56
    :cond_4
    move p1, v1

    .line 57
    :goto_1
    invoke-static {p1}, Lr/k;->g(Z)V

    .line 58
    .line 59
    .line 60
    iget-object p1, v0, Lv/f;->l:Ll1/n;

    .line 61
    .line 62
    invoke-virtual {p1}, Ll1/n;->j()V

    .line 63
    .line 64
    .line 65
    iput v1, v0, Lv/f;->q:I

    .line 66
    .line 67
    iput-object v3, v0, Lv/f;->r:LL/c0;

    .line 68
    .line 69
    iput-object v3, v0, Lv/f;->s:[Lo/n;

    .line 70
    .line 71
    iput-boolean v1, v0, Lv/f;->w:Z

    .line 72
    .line 73
    invoke-virtual {v0}, Lv/f;->o()V

    .line 74
    .line 75
    .line 76
    iget p1, p0, Lv/J;->W:I

    .line 77
    .line 78
    sub-int/2addr p1, v4

    .line 79
    iput p1, p0, Lv/J;->W:I

    .line 80
    .line 81
    return-void
.end method

.method public final c0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lv/J;->J:Lv/b0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lv/b0;->l:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v0, v0, Lv/b0;->n:I

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final d()V
    .locals 48

    move-object/from16 v1, p0

    .line 1
    iget-object v0, v1, Lv/J;->z:Lr/q;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v11

    .line 3
    iget-object v0, v1, Lv/J;->r:Lr/s;

    const/4 v13, 0x2

    invoke-virtual {v0, v13}, Lr/s;->d(I)V

    .line 4
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    iget-object v0, v0, Lv/b0;->a:Lo/O;

    invoke-virtual {v0}, Lo/O;->p()Z

    move-result v0

    const/4 v14, 0x0

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v0, :cond_0

    iget-object v0, v1, Lv/J;->C:Lv/a0;

    .line 5
    iget-boolean v0, v0, Lv/a0;->k:Z

    if-nez v0, :cond_1

    :cond_0
    move v15, v2

    move/from16 v17, v3

    move-wide v13, v9

    goto/16 :goto_22

    .line 6
    :cond_1
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    iget-wide v4, v1, Lv/J;->Y:J

    .line 7
    iget-object v0, v0, Lv/Q;->k:Lv/O;

    if-eqz v0, :cond_3

    .line 8
    iget-object v6, v0, Lv/O;->m:Lv/O;

    if-nez v6, :cond_2

    move v6, v3

    goto :goto_0

    :cond_2
    move v6, v2

    .line 9
    :goto_0
    invoke-static {v6}, Lr/k;->g(Z)V

    .line 10
    iget-boolean v6, v0, Lv/O;->e:Z

    if-eqz v6, :cond_3

    .line 11
    iget-object v6, v0, Lv/O;->a:Ljava/lang/Object;

    .line 12
    iget-wide v7, v0, Lv/O;->p:J

    sub-long/2addr v4, v7

    .line 13
    invoke-interface {v6, v4, v5}, LL/e0;->v(J)V

    .line 14
    :cond_3
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    .line 15
    iget-object v4, v0, Lv/Q;->k:Lv/O;

    if-eqz v4, :cond_5

    .line 16
    iget-object v5, v4, Lv/O;->g:Lv/P;

    iget-boolean v5, v5, Lv/P;->i:Z

    if-nez v5, :cond_4

    .line 17
    invoke-virtual {v4}, Lv/O;->g()Z

    move-result v4

    if-eqz v4, :cond_4

    iget-object v4, v0, Lv/Q;->k:Lv/O;

    iget-object v4, v4, Lv/O;->g:Lv/P;

    iget-wide v4, v4, Lv/P;->e:J

    cmp-long v4, v4, v9

    if-eqz v4, :cond_4

    iget v0, v0, Lv/Q;->m:I

    const/16 v4, 0x64

    if-ge v0, v4, :cond_4

    goto :goto_1

    :cond_4
    move-wide/from16 v23, v9

    goto/16 :goto_a

    .line 18
    :cond_5
    :goto_1
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    iget-wide v4, v1, Lv/J;->Y:J

    iget-object v6, v1, Lv/J;->J:Lv/b0;

    .line 19
    iget-object v7, v0, Lv/Q;->k:Lv/O;

    if-nez v7, :cond_6

    .line 20
    iget-object v4, v6, Lv/b0;->a:Lo/O;

    iget-object v5, v6, Lv/b0;->b:LL/C;

    iget-wide v7, v6, Lv/b0;->c:J

    move-wide/from16 v23, v9

    iget-wide v9, v6, Lv/b0;->s:J

    move-object/from16 v16, v0

    move-object/from16 v17, v4

    move-object/from16 v18, v5

    move-wide/from16 v19, v7

    move-wide/from16 v21, v9

    invoke-virtual/range {v16 .. v22}, Lv/Q;->d(Lo/O;LL/C;JJ)Lv/P;

    move-result-object v0

    goto :goto_2

    :cond_6
    move-wide/from16 v23, v9

    .line 21
    iget-object v6, v6, Lv/b0;->a:Lo/O;

    invoke-virtual {v0, v6, v7, v4, v5}, Lv/Q;->c(Lo/O;Lv/O;J)Lv/P;

    move-result-object v0

    :goto_2
    if-eqz v0, :cond_11

    .line 22
    iget-object v4, v1, Lv/J;->B:Lv/Q;

    .line 23
    iget-object v5, v4, Lv/Q;->k:Lv/O;

    if-nez v5, :cond_7

    const-wide v5, 0xe8d4a51000L

    :goto_3
    move-wide/from16 v27, v5

    goto :goto_4

    .line 24
    :cond_7
    iget-wide v6, v5, Lv/O;->p:J

    .line 25
    iget-object v5, v5, Lv/O;->g:Lv/P;

    iget-wide v8, v5, Lv/P;->e:J

    add-long/2addr v6, v8

    iget-wide v8, v0, Lv/P;->b:J

    sub-long v5, v6, v8

    goto :goto_3

    :goto_4
    move v5, v2

    .line 26
    :goto_5
    iget-object v6, v4, Lv/Q;->p:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-ge v5, v6, :cond_a

    .line 27
    iget-object v6, v4, Lv/Q;->p:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lv/O;

    .line 28
    iget-object v6, v6, Lv/O;->g:Lv/P;

    .line 29
    iget-wide v7, v6, Lv/P;->e:J

    iget-wide v9, v0, Lv/P;->e:J

    cmp-long v16, v7, v23

    if-eqz v16, :cond_8

    cmp-long v7, v7, v9

    if-nez v7, :cond_9

    :cond_8
    iget-wide v7, v6, Lv/P;->b:J

    iget-wide v9, v0, Lv/P;->b:J

    cmp-long v7, v7, v9

    if-nez v7, :cond_9

    iget-object v6, v6, Lv/P;->a:LL/C;

    iget-object v7, v0, Lv/P;->a:LL/C;

    .line 30
    invoke-virtual {v6, v7}, LL/C;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_9

    .line 31
    iget-object v6, v4, Lv/Q;->p:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv/O;

    goto :goto_6

    :cond_9
    add-int/lit8 v5, v5, 0x1

    goto :goto_5

    :cond_a
    move-object v5, v14

    :goto_6
    if-nez v5, :cond_b

    .line 32
    iget-object v5, v4, Lv/Q;->e:LE/w;

    iget-object v5, v5, LE/w;->k:Ljava/lang/Object;

    check-cast v5, Lv/J;

    .line 33
    new-instance v25, Lv/O;

    iget-object v6, v5, Lv/J;->l:[Lv/f;

    iget-object v7, v5, Lv/J;->n:LO/w;

    iget-object v8, v5, Lv/J;->p:Lv/k;

    .line 34
    iget-object v8, v8, Lv/k;->a:LP/e;

    .line 35
    iget-object v9, v5, Lv/J;->C:Lv/a0;

    iget-object v10, v5, Lv/J;->o:LO/x;

    iget-object v5, v5, Lv/J;->e0:Lv/o;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v32, v0

    move-object/from16 v26, v6

    move-object/from16 v29, v7

    move-object/from16 v30, v8

    move-object/from16 v31, v9

    move-object/from16 v33, v10

    invoke-direct/range {v25 .. v33}, Lv/O;-><init>([Lv/f;JLO/w;LP/e;Lv/a0;Lv/P;LO/x;)V

    move-object/from16 v5, v25

    goto :goto_7

    :cond_b
    move-wide/from16 v6, v27

    .line 36
    iput-object v0, v5, Lv/O;->g:Lv/P;

    .line 37
    iput-wide v6, v5, Lv/O;->p:J

    .line 38
    :goto_7
    iget-object v6, v4, Lv/Q;->k:Lv/O;

    if-eqz v6, :cond_d

    .line 39
    iget-object v7, v6, Lv/O;->m:Lv/O;

    if-ne v5, v7, :cond_c

    goto :goto_8

    .line 40
    :cond_c
    invoke-virtual {v6}, Lv/O;->b()V

    .line 41
    iput-object v5, v6, Lv/O;->m:Lv/O;

    .line 42
    invoke-virtual {v6}, Lv/O;->c()V

    goto :goto_8

    .line 43
    :cond_d
    iput-object v5, v4, Lv/Q;->i:Lv/O;

    .line 44
    iput-object v5, v4, Lv/Q;->j:Lv/O;

    .line 45
    :goto_8
    iput-object v14, v4, Lv/Q;->n:Ljava/lang/Object;

    .line 46
    iput-object v5, v4, Lv/Q;->k:Lv/O;

    .line 47
    iget v6, v4, Lv/Q;->m:I

    add-int/2addr v6, v3

    iput v6, v4, Lv/Q;->m:I

    .line 48
    invoke-virtual {v4}, Lv/Q;->k()V

    .line 49
    iget-boolean v4, v5, Lv/O;->d:Z

    if-nez v4, :cond_e

    .line 50
    iget-wide v6, v0, Lv/P;->b:J

    .line 51
    iput-boolean v3, v5, Lv/O;->d:Z

    .line 52
    iget-object v4, v5, Lv/O;->a:Ljava/lang/Object;

    invoke-interface {v4, v1, v6, v7}, LL/A;->f(LL/z;J)V

    goto :goto_9

    .line 53
    :cond_e
    iget-boolean v4, v5, Lv/O;->e:Z

    if-eqz v4, :cond_f

    .line 54
    iget-object v4, v1, Lv/J;->r:Lr/s;

    const/16 v6, 0x8

    iget-object v7, v5, Lv/O;->a:Ljava/lang/Object;

    invoke-virtual {v4, v6, v7}, Lr/s;->a(ILjava/lang/Object;)Lr/r;

    move-result-object v4

    invoke-virtual {v4}, Lr/r;->b()V

    .line 55
    :cond_f
    :goto_9
    iget-object v4, v1, Lv/J;->B:Lv/Q;

    .line 56
    iget-object v4, v4, Lv/Q;->i:Lv/O;

    if-ne v4, v5, :cond_10

    .line 57
    iget-wide v4, v0, Lv/P;->b:J

    invoke-virtual {v1, v4, v5}, Lv/J;->H(J)V

    .line 58
    :cond_10
    invoke-virtual {v1, v2}, Lv/J;->k(Z)V

    .line 59
    :cond_11
    :goto_a
    iget-boolean v0, v1, Lv/J;->Q:Z

    if-eqz v0, :cond_12

    .line 60
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    .line 61
    iget-object v0, v0, Lv/Q;->k:Lv/O;

    .line 62
    invoke-static {v0}, Lv/J;->p(Lv/O;)Z

    move-result v0

    iput-boolean v0, v1, Lv/J;->Q:Z

    .line 63
    invoke-virtual {v1}, Lv/J;->h0()V

    goto :goto_b

    .line 64
    :cond_12
    invoke-virtual {v1}, Lv/J;->t()V

    .line 65
    :goto_b
    iget-object v0, v1, Lv/J;->j:[Lv/f;

    iget-object v9, v1, Lv/J;->B:Lv/Q;

    .line 66
    iget-object v4, v9, Lv/Q;->j:Lv/O;

    if-nez v4, :cond_14

    :cond_13
    :goto_c
    move v10, v2

    move/from16 v17, v3

    goto/16 :goto_16

    .line 67
    :cond_14
    iget-object v5, v4, Lv/O;->m:Lv/O;

    if-eqz v5, :cond_15

    .line 68
    iget-boolean v5, v1, Lv/J;->N:Z

    if-eqz v5, :cond_16

    :cond_15
    move v10, v2

    move/from16 v17, v3

    goto/16 :goto_13

    .line 69
    :cond_16
    iget-boolean v5, v4, Lv/O;->e:Z

    if-nez v5, :cond_17

    goto :goto_c

    :cond_17
    move v5, v2

    .line 70
    :goto_d
    array-length v6, v0

    if-ge v5, v6, :cond_1a

    .line 71
    aget-object v6, v0, v5

    .line 72
    iget-object v7, v4, Lv/O;->c:[LL/c0;

    aget-object v7, v7, v5

    .line 73
    iget-object v8, v6, Lv/f;->r:LL/c0;

    if-ne v8, v7, :cond_13

    if-eqz v7, :cond_19

    .line 74
    invoke-virtual {v6}, Lv/f;->k()Z

    move-result v7

    if-nez v7, :cond_19

    .line 75
    iget-object v7, v4, Lv/O;->m:Lv/O;

    .line 76
    iget-object v8, v4, Lv/O;->g:Lv/P;

    iget-boolean v8, v8, Lv/P;->f:Z

    if-eqz v8, :cond_13

    iget-boolean v8, v7, Lv/O;->e:Z

    if-eqz v8, :cond_13

    instance-of v8, v6, LN/d;

    if-nez v8, :cond_19

    instance-of v8, v6, LF/b;

    if-nez v8, :cond_19

    .line 77
    iget-wide v2, v6, Lv/f;->v:J

    .line 78
    invoke-virtual {v7}, Lv/O;->e()J

    move-result-wide v6

    cmp-long v2, v2, v6

    if-ltz v2, :cond_18

    goto :goto_f

    :cond_18
    :goto_e
    const/4 v10, 0x0

    const/16 v17, 0x1

    goto/16 :goto_16

    :cond_19
    :goto_f
    add-int/lit8 v5, v5, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x1

    goto :goto_d

    .line 79
    :cond_1a
    iget-object v2, v4, Lv/O;->m:Lv/O;

    .line 80
    iget-boolean v3, v2, Lv/O;->e:Z

    if-nez v3, :cond_1b

    iget-wide v5, v1, Lv/J;->Y:J

    .line 81
    invoke-virtual {v2}, Lv/O;->e()J

    move-result-wide v2

    cmp-long v2, v5, v2

    if-gez v2, :cond_1b

    goto :goto_e

    .line 82
    :cond_1b
    iget-object v2, v4, Lv/O;->o:LO/x;

    .line 83
    iget-object v3, v9, Lv/Q;->j:Lv/O;

    .line 84
    invoke-static {v3}, Lr/k;->h(Ljava/lang/Object;)V

    .line 85
    iget-object v3, v3, Lv/O;->m:Lv/O;

    .line 86
    iput-object v3, v9, Lv/Q;->j:Lv/O;

    .line 87
    invoke-virtual {v9}, Lv/Q;->k()V

    .line 88
    iget-object v3, v9, Lv/Q;->j:Lv/O;

    invoke-static {v3}, Lr/k;->h(Ljava/lang/Object;)V

    .line 89
    iget-object v5, v3, Lv/O;->o:LO/x;

    .line 90
    iget-object v6, v1, Lv/J;->J:Lv/b0;

    iget-object v6, v6, Lv/b0;->a:Lo/O;

    iget-object v7, v3, Lv/O;->g:Lv/P;

    iget-object v7, v7, Lv/P;->a:LL/C;

    iget-object v4, v4, Lv/O;->g:Lv/P;

    iget-object v4, v4, Lv/P;->a:LL/C;

    move-object/from16 v16, v2

    move-object/from16 v17, v3

    move-object v2, v6

    move-object v3, v7

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    const/16 v18, 0x0

    const/4 v8, 0x0

    move-object/from16 v19, v5

    move-object v5, v4

    move-object v4, v2

    move-object/from16 v14, v16

    move-object/from16 v15, v17

    move/from16 v10, v18

    move-object/from16 v13, v19

    const/16 v17, 0x1

    invoke-virtual/range {v1 .. v8}, Lv/J;->l0(Lo/O;LL/C;Lo/O;LL/C;JZ)V

    .line 91
    iget-boolean v2, v15, Lv/O;->e:Z

    if-eqz v2, :cond_1e

    iget-object v2, v15, Lv/O;->a:Ljava/lang/Object;

    .line 92
    invoke-interface {v2}, LL/A;->h()J

    move-result-wide v2

    cmp-long v2, v2, v23

    if-eqz v2, :cond_1e

    .line 93
    invoke-virtual {v15}, Lv/O;->e()J

    move-result-wide v2

    .line 94
    array-length v4, v0

    move v5, v10

    :goto_10
    if-ge v5, v4, :cond_1d

    aget-object v6, v0, v5

    .line 95
    iget-object v7, v6, Lv/f;->r:LL/c0;

    if-eqz v7, :cond_1c

    .line 96
    invoke-static {v6, v2, v3}, Lv/J;->R(Lv/f;J)V

    :cond_1c
    add-int/lit8 v5, v5, 0x1

    goto :goto_10

    .line 97
    :cond_1d
    invoke-virtual {v15}, Lv/O;->g()Z

    move-result v0

    if-nez v0, :cond_25

    .line 98
    invoke-virtual {v9, v15}, Lv/Q;->l(Lv/O;)Z

    .line 99
    invoke-virtual {v1, v10}, Lv/J;->k(Z)V

    .line 100
    invoke-virtual {v1}, Lv/J;->t()V

    goto/16 :goto_16

    :cond_1e
    move v2, v10

    .line 101
    :goto_11
    array-length v3, v0

    if-ge v2, v3, :cond_25

    .line 102
    invoke-virtual {v14, v2}, LO/x;->b(I)Z

    move-result v3

    .line 103
    invoke-virtual {v13, v2}, LO/x;->b(I)Z

    move-result v4

    if-eqz v3, :cond_21

    .line 104
    aget-object v3, v0, v2

    .line 105
    iget-boolean v3, v3, Lv/f;->w:Z

    if-nez v3, :cond_21

    .line 106
    iget-object v3, v1, Lv/J;->l:[Lv/f;

    aget-object v3, v3, v2

    .line 107
    iget v3, v3, Lv/f;->k:I

    const/4 v5, -0x2

    if-ne v3, v5, :cond_1f

    move/from16 v3, v17

    goto :goto_12

    :cond_1f
    move v3, v10

    .line 108
    :goto_12
    iget-object v5, v14, LO/x;->b:[Lv/g0;

    aget-object v5, v5, v2

    .line 109
    iget-object v6, v13, LO/x;->b:[Lv/g0;

    aget-object v6, v6, v2

    if-eqz v4, :cond_20

    .line 110
    invoke-virtual {v6, v5}, Lv/g0;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_20

    if-eqz v3, :cond_21

    .line 111
    :cond_20
    aget-object v3, v0, v2

    .line 112
    invoke-virtual {v15}, Lv/O;->e()J

    move-result-wide v4

    .line 113
    invoke-static {v3, v4, v5}, Lv/J;->R(Lv/f;J)V

    :cond_21
    add-int/lit8 v2, v2, 0x1

    goto :goto_11

    .line 114
    :goto_13
    iget-object v2, v4, Lv/O;->g:Lv/P;

    iget-boolean v2, v2, Lv/P;->i:Z

    if-nez v2, :cond_22

    iget-boolean v2, v1, Lv/J;->N:Z

    if-eqz v2, :cond_25

    :cond_22
    move v2, v10

    .line 115
    :goto_14
    array-length v3, v0

    if-ge v2, v3, :cond_25

    .line 116
    aget-object v3, v0, v2

    .line 117
    iget-object v5, v4, Lv/O;->c:[LL/c0;

    aget-object v5, v5, v2

    if-eqz v5, :cond_24

    .line 118
    iget-object v6, v3, Lv/f;->r:LL/c0;

    if-ne v6, v5, :cond_24

    .line 119
    invoke-virtual {v3}, Lv/f;->k()Z

    move-result v5

    if-eqz v5, :cond_24

    .line 120
    iget-object v5, v4, Lv/O;->g:Lv/P;

    iget-wide v5, v5, Lv/P;->e:J

    cmp-long v7, v5, v23

    if-eqz v7, :cond_23

    const-wide/high16 v7, -0x8000000000000000L

    cmp-long v7, v5, v7

    if-eqz v7, :cond_23

    .line 121
    iget-wide v7, v4, Lv/O;->p:J

    add-long/2addr v7, v5

    goto :goto_15

    :cond_23
    move-wide/from16 v7, v23

    .line 122
    :goto_15
    invoke-static {v3, v7, v8}, Lv/J;->R(Lv/f;J)V

    :cond_24
    add-int/lit8 v2, v2, 0x1

    goto :goto_14

    .line 123
    :cond_25
    :goto_16
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    .line 124
    iget-object v2, v0, Lv/Q;->j:Lv/O;

    if-eqz v2, :cond_31

    .line 125
    iget-object v0, v0, Lv/Q;->i:Lv/O;

    if-eq v0, v2, :cond_31

    .line 126
    iget-boolean v0, v2, Lv/O;->h:Z

    if-eqz v0, :cond_26

    goto/16 :goto_1c

    .line 127
    :cond_26
    iget-object v0, v2, Lv/O;->o:LO/x;

    iget-object v3, v2, Lv/O;->c:[LL/c0;

    move v4, v10

    move v5, v4

    .line 128
    :goto_17
    iget-object v6, v1, Lv/J;->j:[Lv/f;

    array-length v7, v6

    if-ge v4, v7, :cond_30

    .line 129
    aget-object v6, v6, v4

    .line 130
    invoke-static {v6}, Lv/J;->q(Lv/f;)Z

    move-result v7

    if-nez v7, :cond_27

    goto/16 :goto_1b

    .line 131
    :cond_27
    iget-object v7, v6, Lv/f;->r:LL/c0;

    .line 132
    aget-object v8, v3, v4

    if-eq v7, v8, :cond_28

    move/from16 v7, v17

    goto :goto_18

    :cond_28
    move v7, v10

    .line 133
    :goto_18
    invoke-virtual {v0, v4}, LO/x;->b(I)Z

    move-result v8

    if-eqz v8, :cond_29

    if-nez v7, :cond_29

    goto :goto_1b

    .line 134
    :cond_29
    iget-boolean v7, v6, Lv/f;->w:Z

    if-nez v7, :cond_2d

    .line 135
    iget-object v7, v0, LO/x;->c:[LO/t;

    aget-object v7, v7, v4

    if-eqz v7, :cond_2a

    .line 136
    invoke-interface {v7}, LO/t;->length()I

    move-result v8

    goto :goto_19

    :cond_2a
    move v8, v10

    .line 137
    :goto_19
    new-array v9, v8, [Lo/n;

    move v13, v10

    :goto_1a
    if-ge v13, v8, :cond_2b

    .line 138
    invoke-interface {v7, v13}, LO/t;->c(I)Lo/n;

    move-result-object v14

    aput-object v14, v9, v13

    add-int/lit8 v13, v13, 0x1

    goto :goto_1a

    .line 139
    :cond_2b
    aget-object v27, v3, v4

    .line 140
    invoke-virtual {v2}, Lv/O;->e()J

    move-result-wide v28

    .line 141
    iget-wide v7, v2, Lv/O;->p:J

    .line 142
    iget-object v13, v2, Lv/O;->g:Lv/P;

    iget-object v13, v13, Lv/P;->a:LL/C;

    move-object/from16 v25, v6

    move-wide/from16 v30, v7

    move-object/from16 v26, v9

    move-object/from16 v32, v13

    .line 143
    invoke-virtual/range {v25 .. v32}, Lv/f;->y([Lo/n;LL/c0;JJLL/C;)V

    .line 144
    iget-boolean v6, v1, Lv/J;->V:Z

    if-eqz v6, :cond_2f

    if-nez v6, :cond_2c

    goto :goto_1b

    .line 145
    :cond_2c
    iput-boolean v10, v1, Lv/J;->V:Z

    .line 146
    iget-object v6, v1, Lv/J;->J:Lv/b0;

    iget-boolean v6, v6, Lv/b0;->p:Z

    if-eqz v6, :cond_2f

    .line 147
    iget-object v6, v1, Lv/J;->r:Lr/s;

    const/4 v7, 0x2

    invoke-virtual {v6, v7}, Lr/s;->e(I)Z

    goto :goto_1b

    :cond_2d
    move-object/from16 v25, v6

    .line 148
    invoke-virtual/range {v25 .. v25}, Lv/f;->l()Z

    move-result v6

    if-eqz v6, :cond_2e

    .line 149
    invoke-virtual {v1, v4}, Lv/J;->c(I)V

    goto :goto_1b

    :cond_2e
    move/from16 v5, v17

    :cond_2f
    :goto_1b
    add-int/lit8 v4, v4, 0x1

    goto :goto_17

    :cond_30
    if-nez v5, :cond_31

    .line 150
    array-length v0, v6

    new-array v0, v0, [Z

    iget-object v2, v1, Lv/J;->B:Lv/Q;

    .line 151
    iget-object v2, v2, Lv/Q;->j:Lv/O;

    .line 152
    invoke-virtual {v2}, Lv/O;->e()J

    move-result-wide v2

    .line 153
    invoke-virtual {v1, v0, v2, v3}, Lv/J;->e([ZJ)V

    .line 154
    :cond_31
    :goto_1c
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    move v2, v10

    .line 155
    :goto_1d
    invoke-virtual {v1}, Lv/J;->c0()Z

    move-result v3

    if-nez v3, :cond_33

    :cond_32
    :goto_1e
    move v15, v10

    move-wide/from16 v13, v23

    goto/16 :goto_21

    .line 156
    :cond_33
    iget-boolean v3, v1, Lv/J;->N:Z

    if-eqz v3, :cond_34

    goto :goto_1e

    .line 157
    :cond_34
    iget-object v3, v0, Lv/Q;->i:Lv/O;

    if-nez v3, :cond_35

    goto :goto_1e

    .line 158
    :cond_35
    iget-object v3, v3, Lv/O;->m:Lv/O;

    if-eqz v3, :cond_32

    .line 159
    iget-wide v4, v1, Lv/J;->Y:J

    .line 160
    invoke-virtual {v3}, Lv/O;->e()J

    move-result-wide v6

    cmp-long v4, v4, v6

    if-ltz v4, :cond_32

    iget-boolean v3, v3, Lv/O;->h:Z

    if-eqz v3, :cond_32

    if-eqz v2, :cond_36

    .line 161
    invoke-virtual {v1}, Lv/J;->v()V

    .line 162
    :cond_36
    invoke-virtual {v0}, Lv/Q;->a()Lv/O;

    move-result-object v2

    .line 163
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    iget-object v3, v1, Lv/J;->J:Lv/b0;

    iget-object v3, v3, Lv/b0;->b:LL/C;

    iget-object v3, v3, LL/C;->a:Ljava/lang/Object;

    iget-object v4, v2, Lv/O;->g:Lv/P;

    iget-object v4, v4, Lv/P;->a:LL/C;

    iget-object v4, v4, LL/C;->a:Ljava/lang/Object;

    .line 165
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_37

    iget-object v3, v1, Lv/J;->J:Lv/b0;

    iget-object v3, v3, Lv/b0;->b:LL/C;

    iget v4, v3, LL/C;->b:I

    const/4 v5, -0x1

    if-ne v4, v5, :cond_37

    iget-object v4, v2, Lv/O;->g:Lv/P;

    iget-object v4, v4, Lv/P;->a:LL/C;

    iget v6, v4, LL/C;->b:I

    if-ne v6, v5, :cond_37

    iget v3, v3, LL/C;->e:I

    iget v4, v4, LL/C;->e:I

    if-eq v3, v4, :cond_37

    move/from16 v3, v17

    goto :goto_1f

    :cond_37
    move v3, v10

    .line 166
    :goto_1f
    iget-object v2, v2, Lv/O;->g:Lv/P;

    iget-object v4, v2, Lv/P;->a:LL/C;

    move v5, v3

    move-object v6, v4

    iget-wide v3, v2, Lv/P;->b:J

    iget-wide v7, v2, Lv/P;->c:J

    xor-int/lit8 v9, v5, 0x1

    move v2, v10

    const/4 v10, 0x0

    move v13, v2

    move-object v2, v6

    move-wide v5, v7

    move-wide v7, v3

    move v15, v13

    move-wide/from16 v13, v23

    .line 167
    invoke-virtual/range {v1 .. v10}, Lv/J;->o(LL/C;JJJZI)Lv/b0;

    move-result-object v2

    iput-object v2, v1, Lv/J;->J:Lv/b0;

    .line 168
    invoke-virtual {v1}, Lv/J;->G()V

    .line 169
    invoke-virtual {v1}, Lv/J;->k0()V

    .line 170
    iget-object v2, v1, Lv/J;->J:Lv/b0;

    iget v2, v2, Lv/b0;->e:I

    const/4 v3, 0x3

    if-ne v2, v3, :cond_38

    .line 171
    invoke-virtual {v1}, Lv/J;->e0()V

    .line 172
    :cond_38
    iget-object v2, v1, Lv/J;->j:[Lv/f;

    .line 173
    iget-object v3, v0, Lv/Q;->i:Lv/O;

    .line 174
    iget-object v3, v3, Lv/O;->o:LO/x;

    move v4, v15

    .line 175
    :goto_20
    array-length v5, v2

    if-ge v4, v5, :cond_3a

    .line 176
    invoke-virtual {v3, v4}, LO/x;->b(I)Z

    move-result v5

    if-eqz v5, :cond_39

    .line 177
    aget-object v5, v2, v4

    invoke-virtual {v5}, Lv/f;->h()V

    :cond_39
    add-int/lit8 v4, v4, 0x1

    goto :goto_20

    :cond_3a
    move-wide/from16 v23, v13

    move v10, v15

    move/from16 v2, v17

    goto/16 :goto_1d

    .line 178
    :goto_21
    iget-object v0, v1, Lv/J;->e0:Lv/o;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    :goto_22
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    iget v0, v0, Lv/b0;->e:I

    move/from16 v10, v17

    if-eq v0, v10, :cond_6d

    const/4 v2, 0x4

    if-ne v0, v2, :cond_3b

    goto/16 :goto_3e

    .line 180
    :cond_3b
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    .line 181
    iget-object v0, v0, Lv/Q;->i:Lv/O;

    if-nez v0, :cond_3c

    .line 182
    invoke-virtual {v1, v11, v12}, Lv/J;->L(J)V

    return-void

    .line 183
    :cond_3c
    const-string v3, "doSomeWork"

    .line 184
    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 185
    invoke-virtual {v1}, Lv/J;->k0()V

    .line 186
    iget-boolean v3, v0, Lv/O;->e:Z

    if-eqz v3, :cond_46

    .line 187
    iget-object v3, v1, Lv/J;->z:Lr/q;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v3

    .line 189
    invoke-static {v3, v4}, Lr/w;->J(J)J

    move-result-wide v3

    iput-wide v3, v1, Lv/J;->Z:J

    .line 190
    iget-object v3, v0, Lv/O;->a:Ljava/lang/Object;

    iget-object v4, v1, Lv/J;->J:Lv/b0;

    iget-wide v4, v4, Lv/b0;->s:J

    iget-wide v6, v1, Lv/J;->w:J

    sub-long/2addr v4, v6

    invoke-interface {v3, v4, v5}, LL/A;->u(J)V

    move v3, v15

    const/4 v4, 0x1

    const/4 v5, 0x1

    .line 191
    :goto_23
    iget-object v6, v1, Lv/J;->j:[Lv/f;

    array-length v7, v6

    if-ge v3, v7, :cond_45

    .line 192
    aget-object v6, v6, v3

    .line 193
    invoke-static {v6}, Lv/J;->q(Lv/f;)Z

    move-result v7

    if-nez v7, :cond_3d

    .line 194
    invoke-virtual {v1, v3, v15}, Lv/J;->x(IZ)V

    goto :goto_2a

    .line 195
    :cond_3d
    iget-wide v7, v1, Lv/J;->Y:J

    iget-wide v9, v1, Lv/J;->Z:J

    invoke-virtual {v6, v7, v8, v9, v10}, Lv/f;->x(JJ)V

    if-eqz v4, :cond_3e

    .line 196
    invoke-virtual {v6}, Lv/f;->l()Z

    move-result v4

    if-eqz v4, :cond_3e

    const/4 v4, 0x1

    goto :goto_24

    :cond_3e
    move v4, v15

    .line 197
    :goto_24
    iget-object v7, v0, Lv/O;->c:[LL/c0;

    aget-object v7, v7, v3

    .line 198
    iget-object v8, v6, Lv/f;->r:LL/c0;

    if-eq v7, v8, :cond_3f

    const/4 v7, 0x1

    goto :goto_25

    :cond_3f
    move v7, v15

    :goto_25
    if-nez v7, :cond_40

    .line 199
    invoke-virtual {v6}, Lv/f;->k()Z

    move-result v8

    if-eqz v8, :cond_40

    const/4 v8, 0x1

    goto :goto_26

    :cond_40
    move v8, v15

    :goto_26
    if-nez v7, :cond_42

    if-nez v8, :cond_42

    .line 200
    invoke-virtual {v6}, Lv/f;->n()Z

    move-result v7

    if-nez v7, :cond_42

    invoke-virtual {v6}, Lv/f;->l()Z

    move-result v6

    if-eqz v6, :cond_41

    goto :goto_27

    :cond_41
    move v6, v15

    goto :goto_28

    :cond_42
    :goto_27
    const/4 v6, 0x1

    .line 201
    :goto_28
    invoke-virtual {v1, v3, v6}, Lv/J;->x(IZ)V

    if-eqz v5, :cond_43

    if-eqz v6, :cond_43

    const/4 v5, 0x1

    goto :goto_29

    :cond_43
    move v5, v15

    :goto_29
    if-nez v6, :cond_44

    .line 202
    invoke-virtual {v1, v3}, Lv/J;->w(I)V

    :cond_44
    :goto_2a
    add-int/lit8 v3, v3, 0x1

    goto :goto_23

    :cond_45
    move v3, v4

    goto :goto_2b

    .line 203
    :cond_46
    iget-object v3, v0, Lv/O;->a:Ljava/lang/Object;

    invoke-interface {v3}, LL/A;->q()V

    const/4 v3, 0x1

    const/4 v5, 0x1

    .line 204
    :goto_2b
    iget-object v4, v0, Lv/O;->g:Lv/P;

    iget-wide v6, v4, Lv/P;->e:J

    if-eqz v3, :cond_48

    .line 205
    iget-boolean v3, v0, Lv/O;->e:Z

    if-eqz v3, :cond_48

    cmp-long v3, v6, v13

    if-eqz v3, :cond_47

    iget-object v3, v1, Lv/J;->J:Lv/b0;

    iget-wide v3, v3, Lv/b0;->s:J

    cmp-long v3, v6, v3

    if-gtz v3, :cond_48

    :cond_47
    const/4 v3, 0x1

    goto :goto_2c

    :cond_48
    move v3, v15

    :goto_2c
    if-eqz v3, :cond_49

    .line 206
    iget-boolean v4, v1, Lv/J;->N:Z

    if-eqz v4, :cond_49

    .line 207
    iput-boolean v15, v1, Lv/J;->N:Z

    .line 208
    iget-object v4, v1, Lv/J;->J:Lv/b0;

    iget v4, v4, Lv/b0;->n:I

    const/4 v6, 0x5

    invoke-virtual {v1, v15, v4, v15, v6}, Lv/J;->V(ZIZI)V

    :cond_49
    if-eqz v3, :cond_4b

    .line 209
    iget-object v3, v0, Lv/O;->g:Lv/P;

    iget-boolean v3, v3, Lv/P;->i:Z

    if-eqz v3, :cond_4b

    .line 210
    invoke-virtual {v1, v2}, Lv/J;->b0(I)V

    .line 211
    invoke-virtual {v1}, Lv/J;->g0()V

    :cond_4a
    const/4 v10, 0x1

    goto/16 :goto_36

    .line 212
    :cond_4b
    iget-object v3, v1, Lv/J;->J:Lv/b0;

    iget v4, v3, Lv/b0;->e:I

    const/4 v7, 0x2

    if-ne v4, v7, :cond_57

    .line 213
    iget-object v4, v1, Lv/J;->B:Lv/Q;

    iget v6, v1, Lv/J;->W:I

    if-nez v6, :cond_4c

    .line 214
    invoke-virtual {v1}, Lv/J;->r()Z

    move-result v3

    goto/16 :goto_32

    :cond_4c
    if-nez v5, :cond_4e

    :cond_4d
    move v3, v15

    goto/16 :goto_32

    .line 215
    :cond_4e
    iget-boolean v6, v3, Lv/b0;->g:Z

    if-nez v6, :cond_50

    :cond_4f
    :goto_2d
    const/4 v3, 0x1

    goto/16 :goto_32

    .line 216
    :cond_50
    iget-object v6, v4, Lv/Q;->i:Lv/O;

    .line 217
    iget-object v3, v3, Lv/b0;->a:Lo/O;

    iget-object v6, v6, Lv/O;->g:Lv/P;

    iget-object v6, v6, Lv/P;->a:LL/C;

    invoke-virtual {v1, v3, v6}, Lv/J;->d0(Lo/O;LL/C;)Z

    move-result v3

    if-eqz v3, :cond_51

    .line 218
    iget-object v3, v1, Lv/J;->D:Lv/i;

    .line 219
    iget-wide v9, v3, Lv/i;->h:J

    goto :goto_2e

    :cond_51
    move-wide v9, v13

    .line 220
    :goto_2e
    iget-object v3, v4, Lv/Q;->k:Lv/O;

    .line 221
    invoke-virtual {v3}, Lv/O;->g()Z

    move-result v4

    if-eqz v4, :cond_52

    iget-object v4, v3, Lv/O;->g:Lv/P;

    iget-boolean v4, v4, Lv/P;->i:Z

    if-eqz v4, :cond_52

    const/4 v4, 0x1

    goto :goto_2f

    :cond_52
    move v4, v15

    .line 222
    :goto_2f
    iget-object v6, v3, Lv/O;->g:Lv/P;

    iget-object v6, v6, Lv/P;->a:LL/C;

    invoke-virtual {v6}, LL/C;->b()Z

    move-result v6

    if-eqz v6, :cond_53

    iget-boolean v6, v3, Lv/O;->e:Z

    if-nez v6, :cond_53

    const/4 v6, 0x1

    goto :goto_30

    :cond_53
    move v6, v15

    :goto_30
    if-nez v4, :cond_4f

    if-eqz v6, :cond_54

    goto :goto_2d

    .line 223
    :cond_54
    invoke-virtual {v3}, Lv/O;->d()J

    move-result-wide v3

    invoke-virtual {v1, v3, v4}, Lv/J;->h(J)J

    move-result-wide v3

    .line 224
    iget-object v6, v1, Lv/J;->p:Lv/k;

    iget-object v7, v1, Lv/J;->J:Lv/b0;

    iget-object v7, v7, Lv/b0;->a:Lo/O;

    .line 225
    iget-object v7, v1, Lv/J;->x:Lb1/g;

    .line 226
    invoke-virtual {v7}, Lb1/g;->d()Lo/F;

    move-result-object v7

    iget v7, v7, Lo/F;->a:F

    iget-object v8, v1, Lv/J;->J:Lv/b0;

    iget-boolean v8, v8, Lv/b0;->l:Z

    iget-boolean v8, v1, Lv/J;->O:Z

    .line 227
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 228
    invoke-static {v3, v4, v7}, Lr/w;->A(JF)J

    move-result-wide v3

    if-eqz v8, :cond_55

    .line 229
    iget-wide v7, v6, Lv/k;->e:J

    goto :goto_31

    :cond_55
    iget-wide v7, v6, Lv/k;->d:J

    :goto_31
    cmp-long v20, v9, v13

    if-eqz v20, :cond_56

    const-wide/16 v20, 0x2

    .line 230
    div-long v9, v9, v20

    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v7

    :cond_56
    const-wide/16 v9, 0x0

    cmp-long v9, v7, v9

    if-lez v9, :cond_4f

    cmp-long v3, v3, v7

    if-gez v3, :cond_4f

    .line 231
    iget-object v3, v6, Lv/k;->a:LP/e;

    .line 232
    monitor-enter v3

    .line 233
    :try_start_0
    iget v4, v3, LP/e;->d:I

    iget v7, v3, LP/e;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    mul-int/2addr v4, v7

    monitor-exit v3

    .line 234
    invoke-virtual {v6}, Lv/k;->b()I

    move-result v3

    if-lt v4, v3, :cond_4d

    goto/16 :goto_2d

    :catchall_0
    move-exception v0

    .line 235
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :goto_32
    if-eqz v3, :cond_57

    const/4 v3, 0x3

    .line 236
    invoke-virtual {v1, v3}, Lv/J;->b0(I)V

    const/4 v3, 0x0

    .line 237
    iput-object v3, v1, Lv/J;->c0:Lv/m;

    .line 238
    invoke-virtual {v1}, Lv/J;->c0()Z

    move-result v3

    if-eqz v3, :cond_4a

    .line 239
    invoke-virtual {v1, v15, v15}, Lv/J;->m0(ZZ)V

    .line 240
    iget-object v3, v1, Lv/J;->x:Lb1/g;

    const/4 v10, 0x1

    .line 241
    iput-boolean v10, v3, Lb1/g;->k:Z

    .line 242
    iget-object v3, v3, Lb1/g;->l:Ljava/lang/Object;

    check-cast v3, Lv/i0;

    invoke-virtual {v3}, Lv/i0;->f()V

    .line 243
    invoke-virtual {v1}, Lv/J;->e0()V

    goto :goto_36

    :cond_57
    const/4 v10, 0x1

    .line 244
    iget-object v3, v1, Lv/J;->J:Lv/b0;

    iget v3, v3, Lv/b0;->e:I

    const/4 v4, 0x3

    if-ne v3, v4, :cond_60

    iget v3, v1, Lv/J;->W:I

    if-nez v3, :cond_58

    .line 245
    invoke-virtual {v1}, Lv/J;->r()Z

    move-result v3

    if-eqz v3, :cond_59

    goto :goto_36

    :cond_58
    if-nez v5, :cond_60

    .line 246
    :cond_59
    invoke-virtual {v1}, Lv/J;->c0()Z

    move-result v3

    .line 247
    invoke-virtual {v1, v3, v15}, Lv/J;->m0(ZZ)V

    const/4 v7, 0x2

    .line 248
    invoke-virtual {v1, v7}, Lv/J;->b0(I)V

    .line 249
    iget-boolean v3, v1, Lv/J;->O:Z

    if-eqz v3, :cond_5f

    .line 250
    iget-object v3, v1, Lv/J;->B:Lv/Q;

    .line 251
    iget-object v3, v3, Lv/Q;->i:Lv/O;

    :goto_33
    if-eqz v3, :cond_5c

    .line 252
    iget-object v4, v3, Lv/O;->o:LO/x;

    .line 253
    iget-object v4, v4, LO/x;->c:[LO/t;

    array-length v5, v4

    move v6, v15

    :goto_34
    if-ge v6, v5, :cond_5b

    aget-object v7, v4, v6

    if-eqz v7, :cond_5a

    .line 254
    invoke-interface {v7}, LO/t;->t()V

    :cond_5a
    add-int/lit8 v6, v6, 0x1

    goto :goto_34

    .line 255
    :cond_5b
    iget-object v3, v3, Lv/O;->m:Lv/O;

    goto :goto_33

    .line 256
    :cond_5c
    iget-object v3, v1, Lv/J;->D:Lv/i;

    .line 257
    iget-wide v4, v3, Lv/i;->h:J

    cmp-long v6, v4, v13

    if-nez v6, :cond_5d

    goto :goto_35

    .line 258
    :cond_5d
    iget-wide v6, v3, Lv/i;->b:J

    add-long/2addr v4, v6

    iput-wide v4, v3, Lv/i;->h:J

    .line 259
    iget-wide v6, v3, Lv/i;->g:J

    cmp-long v8, v6, v13

    if-eqz v8, :cond_5e

    cmp-long v4, v4, v6

    if-lez v4, :cond_5e

    .line 260
    iput-wide v6, v3, Lv/i;->h:J

    .line 261
    :cond_5e
    iput-wide v13, v3, Lv/i;->l:J

    .line 262
    :cond_5f
    :goto_35
    invoke-virtual {v1}, Lv/J;->g0()V

    .line 263
    :cond_60
    :goto_36
    iget-object v3, v1, Lv/J;->J:Lv/b0;

    iget v3, v3, Lv/b0;->e:I

    const/4 v7, 0x2

    if-ne v3, v7, :cond_63

    move v3, v15

    .line 264
    :goto_37
    iget-object v4, v1, Lv/J;->j:[Lv/f;

    array-length v5, v4

    if-ge v3, v5, :cond_62

    .line 265
    aget-object v4, v4, v3

    invoke-static {v4}, Lv/J;->q(Lv/f;)Z

    move-result v4

    if-eqz v4, :cond_61

    iget-object v4, v1, Lv/J;->j:[Lv/f;

    aget-object v4, v4, v3

    .line 266
    iget-object v4, v4, Lv/f;->r:LL/c0;

    .line 267
    iget-object v5, v0, Lv/O;->c:[LL/c0;

    aget-object v5, v5, v3

    if-ne v4, v5, :cond_61

    .line 268
    invoke-virtual {v1, v3}, Lv/J;->w(I)V

    :cond_61
    add-int/lit8 v3, v3, 0x1

    goto :goto_37

    .line 269
    :cond_62
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    iget-boolean v3, v0, Lv/b0;->g:Z

    if-nez v3, :cond_63

    iget-wide v3, v0, Lv/b0;->r:J

    const-wide/32 v5, 0x7a120

    cmp-long v0, v3, v5

    if-gez v0, :cond_63

    iget-object v0, v1, Lv/J;->B:Lv/Q;

    .line 270
    iget-object v0, v0, Lv/Q;->k:Lv/O;

    .line 271
    invoke-static {v0}, Lv/J;->p(Lv/O;)Z

    move-result v0

    if-eqz v0, :cond_63

    move v0, v10

    goto :goto_38

    :cond_63
    move v0, v15

    :goto_38
    if-nez v0, :cond_64

    .line 272
    iput-wide v13, v1, Lv/J;->d0:J

    goto :goto_39

    .line 273
    :cond_64
    iget-wide v3, v1, Lv/J;->d0:J

    cmp-long v0, v3, v13

    if-nez v0, :cond_65

    .line 274
    iget-object v0, v1, Lv/J;->z:Lr/q;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 275
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v3

    .line 276
    iput-wide v3, v1, Lv/J;->d0:J

    goto :goto_39

    .line 277
    :cond_65
    iget-object v0, v1, Lv/J;->z:Lr/q;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v3

    .line 279
    iget-wide v5, v1, Lv/J;->d0:J

    sub-long/2addr v3, v5

    const-wide/16 v5, 0xfa0

    cmp-long v0, v3, v5

    if-gez v0, :cond_6c

    .line 280
    :goto_39
    invoke-virtual {v1}, Lv/J;->c0()Z

    move-result v0

    if-eqz v0, :cond_66

    iget-object v0, v1, Lv/J;->J:Lv/b0;

    iget v0, v0, Lv/b0;->e:I

    const/4 v3, 0x3

    if-ne v0, v3, :cond_66

    move v0, v10

    goto :goto_3a

    :cond_66
    move v0, v15

    .line 281
    :goto_3a
    iget-boolean v3, v1, Lv/J;->V:Z

    if-eqz v3, :cond_67

    iget-boolean v3, v1, Lv/J;->U:Z

    if-eqz v3, :cond_67

    if-eqz v0, :cond_67

    goto :goto_3b

    :cond_67
    move v10, v15

    .line 282
    :goto_3b
    iget-object v3, v1, Lv/J;->J:Lv/b0;

    iget-boolean v4, v3, Lv/b0;->p:Z

    if-eq v4, v10, :cond_68

    .line 283
    new-instance v20, Lv/b0;

    .line 284
    iget-object v4, v3, Lv/b0;->a:Lo/O;

    .line 285
    iget-object v5, v3, Lv/b0;->b:LL/C;

    iget-wide v6, v3, Lv/b0;->c:J

    iget-wide v8, v3, Lv/b0;->d:J

    iget v13, v3, Lv/b0;->e:I

    iget-object v14, v3, Lv/b0;->f:Lv/m;

    iget-boolean v2, v3, Lv/b0;->g:Z

    iget-object v15, v3, Lv/b0;->h:LL/k0;

    move/from16 v47, v0

    iget-object v0, v3, Lv/b0;->i:LO/x;

    move-object/from16 v31, v0

    iget-object v0, v3, Lv/b0;->j:Ljava/util/List;

    move-object/from16 v32, v0

    iget-object v0, v3, Lv/b0;->k:LL/C;

    move-object/from16 v33, v0

    iget-boolean v0, v3, Lv/b0;->l:Z

    move/from16 v34, v0

    iget v0, v3, Lv/b0;->m:I

    move/from16 v35, v0

    iget v0, v3, Lv/b0;->n:I

    move/from16 v36, v0

    iget-object v0, v3, Lv/b0;->o:Lo/F;

    move-object/from16 v21, v4

    move-object/from16 v22, v5

    iget-wide v4, v3, Lv/b0;->q:J

    move-wide/from16 v38, v4

    iget-wide v4, v3, Lv/b0;->r:J

    move-wide/from16 v40, v4

    iget-wide v4, v3, Lv/b0;->s:J

    move/from16 v29, v2

    iget-wide v2, v3, Lv/b0;->t:J

    move-object/from16 v37, v0

    move-wide/from16 v44, v2

    move-wide/from16 v42, v4

    move-wide/from16 v23, v6

    move-wide/from16 v25, v8

    move/from16 v46, v10

    move/from16 v27, v13

    move-object/from16 v28, v14

    move-object/from16 v30, v15

    invoke-direct/range {v20 .. v46}, Lv/b0;-><init>(Lo/O;LL/C;JJILv/m;ZLL/k0;LO/x;Ljava/util/List;LL/C;ZIILo/F;JJJJZ)V

    move-object/from16 v0, v20

    .line 286
    iput-object v0, v1, Lv/J;->J:Lv/b0;

    const/4 v15, 0x0

    goto :goto_3c

    :cond_68
    move/from16 v47, v0

    move/from16 v46, v10

    .line 287
    :goto_3c
    iput-boolean v15, v1, Lv/J;->U:Z

    if-nez v46, :cond_6b

    .line 288
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    iget v0, v0, Lv/b0;->e:I

    const/4 v2, 0x4

    if-ne v0, v2, :cond_69

    goto :goto_3d

    :cond_69
    if-nez v47, :cond_6a

    const/4 v7, 0x2

    if-eq v0, v7, :cond_6a

    const/4 v3, 0x3

    if-ne v0, v3, :cond_6b

    .line 289
    iget v0, v1, Lv/J;->W:I

    if-eqz v0, :cond_6b

    .line 290
    :cond_6a
    invoke-virtual {v1, v11, v12}, Lv/J;->L(J)V

    .line 291
    :cond_6b
    :goto_3d
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    .line 292
    :cond_6c
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Playback stuck buffering and not loading"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6d
    :goto_3e
    return-void
.end method

.method public final d0(Lo/O;LL/C;)Z
    .locals 2

    .line 1
    invoke-virtual {p2}, LL/C;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Lo/O;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p2, p2, LL/C;->a:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v0, p0, Lv/J;->v:Lo/M;

    .line 17
    .line 18
    invoke-virtual {p1, p2, v0}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget p2, p2, Lo/M;->c:I

    .line 23
    .line 24
    iget-object v0, p0, Lv/J;->u:Lo/N;

    .line 25
    .line 26
    invoke-virtual {p1, p2, v0}, Lo/O;->n(ILo/N;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lo/N;->a()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget-boolean p1, v0, Lo/N;->i:Z

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    iget-wide p1, v0, Lo/N;->f:J

    .line 40
    .line 41
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    cmp-long p1, p1, v0

    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    const/4 p1, 0x1

    .line 51
    return p1

    .line 52
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 53
    return p1
.end method

.method public final e([ZJ)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v9, v0, Lv/J;->B:Lv/Q;

    .line 4
    .line 5
    iget-object v10, v9, Lv/Q;->j:Lv/O;

    .line 6
    .line 7
    iget-object v11, v10, Lv/O;->o:LO/x;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    iget-object v13, v0, Lv/J;->j:[Lv/f;

    .line 11
    .line 12
    array-length v2, v13

    .line 13
    iget-object v14, v0, Lv/J;->k:Ljava/util/Set;

    .line 14
    .line 15
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v11, v1}, LO/x;->b(I)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    aget-object v2, v13, v1

    .line 24
    .line 25
    invoke-interface {v14, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    aget-object v2, v13, v1

    .line 32
    .line 33
    invoke-virtual {v2}, Lv/f;->z()V

    .line 34
    .line 35
    .line 36
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v15, 0x0

    .line 40
    :goto_1
    array-length v1, v13

    .line 41
    if-ge v15, v1, :cond_e

    .line 42
    .line 43
    invoke-virtual {v11, v15}, LO/x;->b(I)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_c

    .line 48
    .line 49
    aget-boolean v1, p1, v15

    .line 50
    .line 51
    move v3, v1

    .line 52
    aget-object v1, v13, v15

    .line 53
    .line 54
    invoke-static {v1}, Lv/J;->q(Lv/f;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_2

    .line 59
    .line 60
    goto/16 :goto_a

    .line 61
    .line 62
    :cond_2
    iget-object v4, v9, Lv/Q;->j:Lv/O;

    .line 63
    .line 64
    iget-object v5, v9, Lv/Q;->i:Lv/O;

    .line 65
    .line 66
    if-ne v4, v5, :cond_3

    .line 67
    .line 68
    const/4 v5, 0x1

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    const/4 v5, 0x0

    .line 71
    :goto_2
    iget-object v6, v4, Lv/O;->o:LO/x;

    .line 72
    .line 73
    iget-object v7, v6, LO/x;->b:[Lv/g0;

    .line 74
    .line 75
    aget-object v7, v7, v15

    .line 76
    .line 77
    iget-object v6, v6, LO/x;->c:[LO/t;

    .line 78
    .line 79
    aget-object v6, v6, v15

    .line 80
    .line 81
    if-eqz v6, :cond_4

    .line 82
    .line 83
    invoke-interface {v6}, LO/t;->length()I

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    goto :goto_3

    .line 88
    :cond_4
    const/4 v8, 0x0

    .line 89
    :goto_3
    new-array v12, v8, [Lo/n;

    .line 90
    .line 91
    const/4 v2, 0x0

    .line 92
    const/16 v16, 0x1

    .line 93
    .line 94
    :goto_4
    if-ge v2, v8, :cond_5

    .line 95
    .line 96
    invoke-interface {v6, v2}, LO/t;->c(I)Lo/n;

    .line 97
    .line 98
    .line 99
    move-result-object v17

    .line 100
    aput-object v17, v12, v2

    .line 101
    .line 102
    add-int/lit8 v2, v2, 0x1

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_5
    invoke-virtual {v0}, Lv/J;->c0()Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_6

    .line 110
    .line 111
    iget-object v2, v0, Lv/J;->J:Lv/b0;

    .line 112
    .line 113
    iget v2, v2, Lv/b0;->e:I

    .line 114
    .line 115
    const/4 v6, 0x3

    .line 116
    if-ne v2, v6, :cond_6

    .line 117
    .line 118
    move/from16 v17, v16

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_6
    const/16 v17, 0x0

    .line 122
    .line 123
    :goto_5
    if-nez v3, :cond_7

    .line 124
    .line 125
    if-eqz v17, :cond_7

    .line 126
    .line 127
    move/from16 v2, v16

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_7
    const/4 v2, 0x0

    .line 131
    :goto_6
    iget v3, v0, Lv/J;->W:I

    .line 132
    .line 133
    add-int/lit8 v3, v3, 0x1

    .line 134
    .line 135
    iput v3, v0, Lv/J;->W:I

    .line 136
    .line 137
    invoke-interface {v14, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    iget-object v3, v4, Lv/O;->c:[LL/c0;

    .line 141
    .line 142
    aget-object v3, v3, v15

    .line 143
    .line 144
    move-object/from16 v18, v9

    .line 145
    .line 146
    iget-wide v8, v4, Lv/O;->p:J

    .line 147
    .line 148
    iget-object v4, v4, Lv/O;->g:Lv/P;

    .line 149
    .line 150
    iget-object v4, v4, Lv/P;->a:LL/C;

    .line 151
    .line 152
    iget v6, v1, Lv/f;->q:I

    .line 153
    .line 154
    if-nez v6, :cond_8

    .line 155
    .line 156
    move/from16 v6, v16

    .line 157
    .line 158
    goto :goto_7

    .line 159
    :cond_8
    const/4 v6, 0x0

    .line 160
    :goto_7
    invoke-static {v6}, Lr/k;->g(Z)V

    .line 161
    .line 162
    .line 163
    iput-object v7, v1, Lv/f;->m:Lv/g0;

    .line 164
    .line 165
    move/from16 v6, v16

    .line 166
    .line 167
    iput v6, v1, Lv/f;->q:I

    .line 168
    .line 169
    invoke-virtual {v1, v2, v5}, Lv/f;->p(ZZ)V

    .line 170
    .line 171
    .line 172
    move-wide v6, v8

    .line 173
    move v9, v2

    .line 174
    move-object v8, v4

    .line 175
    move-object v2, v12

    .line 176
    move v12, v5

    .line 177
    move-wide/from16 v4, p2

    .line 178
    .line 179
    invoke-virtual/range {v1 .. v8}, Lv/f;->y([Lo/n;LL/c0;JJLL/C;)V

    .line 180
    .line 181
    .line 182
    const/4 v2, 0x0

    .line 183
    iput-boolean v2, v1, Lv/f;->w:Z

    .line 184
    .line 185
    iput-wide v4, v1, Lv/f;->u:J

    .line 186
    .line 187
    iput-wide v4, v1, Lv/f;->v:J

    .line 188
    .line 189
    invoke-virtual {v1, v4, v5, v9}, Lv/f;->q(JZ)V

    .line 190
    .line 191
    .line 192
    new-instance v3, Lv/E;

    .line 193
    .line 194
    invoke-direct {v3, v0}, Lv/E;-><init>(Lv/J;)V

    .line 195
    .line 196
    .line 197
    const/16 v6, 0xb

    .line 198
    .line 199
    invoke-interface {v1, v6, v3}, Lv/d0;->b(ILjava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    iget-object v3, v0, Lv/J;->x:Lb1/g;

    .line 203
    .line 204
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v1}, Lv/f;->i()Lv/N;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    const/4 v7, 0x2

    .line 212
    if-eqz v6, :cond_a

    .line 213
    .line 214
    iget-object v8, v3, Lb1/g;->o:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast v8, Lv/N;

    .line 217
    .line 218
    if-eq v6, v8, :cond_a

    .line 219
    .line 220
    if-nez v8, :cond_9

    .line 221
    .line 222
    iput-object v6, v3, Lb1/g;->o:Ljava/lang/Object;

    .line 223
    .line 224
    iput-object v1, v3, Lb1/g;->n:Ljava/lang/Object;

    .line 225
    .line 226
    iget-object v3, v3, Lb1/g;->l:Ljava/lang/Object;

    .line 227
    .line 228
    check-cast v3, Lv/i0;

    .line 229
    .line 230
    iget-object v3, v3, Lv/i0;->n:Lo/F;

    .line 231
    .line 232
    check-cast v6, Lx/y;

    .line 233
    .line 234
    invoke-virtual {v6, v3}, Lx/y;->c(Lo/F;)V

    .line 235
    .line 236
    .line 237
    goto :goto_8

    .line 238
    :cond_9
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 239
    .line 240
    const-string v2, "Multiple renderer media clocks enabled."

    .line 241
    .line 242
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    new-instance v2, Lv/m;

    .line 246
    .line 247
    const/16 v3, 0x3e8

    .line 248
    .line 249
    invoke-direct {v2, v7, v1, v3}, Lv/m;-><init>(ILjava/lang/Exception;I)V

    .line 250
    .line 251
    .line 252
    throw v2

    .line 253
    :cond_a
    :goto_8
    if-eqz v17, :cond_d

    .line 254
    .line 255
    if-eqz v12, :cond_d

    .line 256
    .line 257
    iget v3, v1, Lv/f;->q:I

    .line 258
    .line 259
    const/4 v6, 0x1

    .line 260
    if-ne v3, v6, :cond_b

    .line 261
    .line 262
    const/16 v16, 0x1

    .line 263
    .line 264
    goto :goto_9

    .line 265
    :cond_b
    move/from16 v16, v2

    .line 266
    .line 267
    :goto_9
    invoke-static/range {v16 .. v16}, Lr/k;->g(Z)V

    .line 268
    .line 269
    .line 270
    iput v7, v1, Lv/f;->q:I

    .line 271
    .line 272
    invoke-virtual {v1}, Lv/f;->t()V

    .line 273
    .line 274
    .line 275
    goto :goto_b

    .line 276
    :cond_c
    :goto_a
    move-wide/from16 v4, p2

    .line 277
    .line 278
    move-object/from16 v18, v9

    .line 279
    .line 280
    const/4 v2, 0x0

    .line 281
    :cond_d
    :goto_b
    add-int/lit8 v15, v15, 0x1

    .line 282
    .line 283
    move-object/from16 v9, v18

    .line 284
    .line 285
    goto/16 :goto_1

    .line 286
    .line 287
    :cond_e
    const/4 v6, 0x1

    .line 288
    iput-boolean v6, v10, Lv/O;->h:Z

    .line 289
    .line 290
    return-void
.end method

.method public final e0()V
    .locals 6

    .line 1
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 2
    .line 3
    iget-object v0, v0, Lv/Q;->i:Lv/O;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    iget-object v0, v0, Lv/O;->o:LO/x;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    move v2, v1

    .line 12
    :goto_0
    iget-object v3, p0, Lv/J;->j:[Lv/f;

    .line 13
    .line 14
    array-length v4, v3

    .line 15
    if-ge v2, v4, :cond_3

    .line 16
    .line 17
    invoke-virtual {v0, v2}, LO/x;->b(I)Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_2

    .line 22
    .line 23
    aget-object v3, v3, v2

    .line 24
    .line 25
    iget v4, v3, Lv/f;->q:I

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    if-ne v4, v5, :cond_2

    .line 29
    .line 30
    if-ne v4, v5, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v5, v1

    .line 34
    :goto_1
    invoke-static {v5}, Lr/k;->g(Z)V

    .line 35
    .line 36
    .line 37
    const/4 v4, 0x2

    .line 38
    iput v4, v3, Lv/f;->q:I

    .line 39
    .line 40
    invoke-virtual {v3}, Lv/f;->t()V

    .line 41
    .line 42
    .line 43
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    :goto_2
    return-void
.end method

.method public final f(Lo/O;Ljava/lang/Object;J)J
    .locals 4

    .line 1
    iget-object v0, p0, Lv/J;->v:Lo/M;

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget p2, p2, Lo/M;->c:I

    .line 8
    .line 9
    iget-object v1, p0, Lv/J;->u:Lo/N;

    .line 10
    .line 11
    invoke-virtual {p1, p2, v1}, Lo/O;->n(ILo/N;)V

    .line 12
    .line 13
    .line 14
    iget-wide p1, v1, Lo/N;->f:J

    .line 15
    .line 16
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    cmp-long p1, p1, v2

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Lo/N;->a()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    iget-boolean p1, v1, Lo/N;->i:Z

    .line 32
    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-wide p1, v1, Lo/N;->g:J

    .line 37
    .line 38
    invoke-static {p1, p2}, Lr/w;->x(J)J

    .line 39
    .line 40
    .line 41
    move-result-wide p1

    .line 42
    iget-wide v1, v1, Lo/N;->f:J

    .line 43
    .line 44
    sub-long/2addr p1, v1

    .line 45
    invoke-static {p1, p2}, Lr/w;->J(J)J

    .line 46
    .line 47
    .line 48
    move-result-wide p1

    .line 49
    iget-wide v0, v0, Lo/M;->e:J

    .line 50
    .line 51
    add-long/2addr p3, v0

    .line 52
    sub-long/2addr p1, p3

    .line 53
    return-wide p1

    .line 54
    :cond_1
    :goto_0
    return-wide v2
.end method

.method public final f0(ZZ)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    iget-boolean p1, p0, Lv/J;->T:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p1, v1

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    move p1, v0

    .line 13
    :goto_1
    invoke-virtual {p0, p1, v1, v0, v1}, Lv/J;->F(ZZZZ)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lv/J;->K:Lv/G;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lv/G;->c(I)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lv/J;->p:Lv/k;

    .line 22
    .line 23
    iget-object p2, p1, Lv/k;->h:Ljava/util/HashMap;

    .line 24
    .line 25
    iget-object v1, p0, Lv/J;->F:Lw/j;

    .line 26
    .line 27
    invoke-virtual {p2, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Lv/k;->d()V

    .line 34
    .line 35
    .line 36
    :cond_2
    invoke-virtual {p0, v0}, Lv/J;->b0(I)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final g(Lo/O;)Landroid/util/Pair;
    .locals 9

    .line 1
    invoke-virtual {p1}, Lo/O;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Lv/b0;->u:LL/C;

    .line 10
    .line 11
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    iget-boolean v0, p0, Lv/J;->S:Z

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lo/O;->a(Z)I

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    iget-object v5, p0, Lv/J;->v:Lo/M;

    .line 27
    .line 28
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    iget-object v4, p0, Lv/J;->u:Lo/N;

    .line 34
    .line 35
    move-object v3, p1

    .line 36
    invoke-virtual/range {v3 .. v8}, Lo/O;->i(Lo/N;Lo/M;IJ)Landroid/util/Pair;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 41
    .line 42
    iget-object v4, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {v0, v3, v4, v1, v2}, Lv/Q;->n(Lo/O;Ljava/lang/Object;J)LL/C;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, Ljava/lang/Long;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 53
    .line 54
    .line 55
    move-result-wide v4

    .line 56
    invoke-virtual {v0}, LL/C;->b()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_1

    .line 61
    .line 62
    iget-object p1, v0, LL/C;->a:Ljava/lang/Object;

    .line 63
    .line 64
    iget-object v4, p0, Lv/J;->v:Lo/M;

    .line 65
    .line 66
    invoke-virtual {v3, p1, v4}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 67
    .line 68
    .line 69
    iget p1, v0, LL/C;->c:I

    .line 70
    .line 71
    iget v3, v0, LL/C;->b:I

    .line 72
    .line 73
    invoke-virtual {v4, v3}, Lo/M;->e(I)I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-ne p1, v3, :cond_2

    .line 78
    .line 79
    iget-object p1, v4, Lo/M;->g:Lo/b;

    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    move-wide v1, v4

    .line 86
    :cond_2
    :goto_0
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {v0, p1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1
.end method

.method public final g0()V
    .locals 8

    .line 1
    iget-object v0, p0, Lv/J;->x:Lb1/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, v0, Lb1/g;->k:Z

    .line 5
    .line 6
    iget-object v0, v0, Lb1/g;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lv/i0;

    .line 9
    .line 10
    iget-boolean v2, v0, Lv/i0;->k:Z

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lv/i0;->e()J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    invoke-virtual {v0, v2, v3}, Lv/i0;->b(J)V

    .line 19
    .line 20
    .line 21
    iput-boolean v1, v0, Lv/i0;->k:Z

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lv/J;->j:[Lv/f;

    .line 24
    .line 25
    array-length v2, v0

    .line 26
    move v3, v1

    .line 27
    :goto_0
    if-ge v3, v2, :cond_3

    .line 28
    .line 29
    aget-object v4, v0, v3

    .line 30
    .line 31
    invoke-static {v4}, Lv/J;->q(Lv/f;)Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_2

    .line 36
    .line 37
    iget v5, v4, Lv/f;->q:I

    .line 38
    .line 39
    const/4 v6, 0x2

    .line 40
    if-ne v5, v6, :cond_2

    .line 41
    .line 42
    const/4 v7, 0x1

    .line 43
    if-ne v5, v6, :cond_1

    .line 44
    .line 45
    move v5, v7

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v5, v1

    .line 48
    :goto_1
    invoke-static {v5}, Lr/k;->g(Z)V

    .line 49
    .line 50
    .line 51
    iput v7, v4, Lv/f;->q:I

    .line 52
    .line 53
    invoke-virtual {v4}, Lv/f;->u()V

    .line 54
    .line 55
    .line 56
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    return-void
.end method

.method public final h(J)J
    .locals 7

    .line 1
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 2
    .line 3
    iget-object v0, v0, Lv/Q;->k:Lv/O;

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-wide v1

    .line 10
    :cond_0
    iget-wide v3, p0, Lv/J;->Y:J

    .line 11
    .line 12
    iget-wide v5, v0, Lv/O;->p:J

    .line 13
    .line 14
    sub-long/2addr v3, v5

    .line 15
    sub-long/2addr p1, v3

    .line 16
    invoke-static {v1, v2, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    return-wide p1
.end method

.method public final h0()V
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lv/J;->B:Lv/Q;

    .line 4
    .line 5
    iget-object v1, v1, Lv/Q;->k:Lv/O;

    .line 6
    .line 7
    iget-boolean v2, v0, Lv/J;->Q:Z

    .line 8
    .line 9
    if-nez v2, :cond_1

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, v1, Lv/O;->a:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-interface {v1}, LL/e0;->d()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :goto_0
    move v11, v1

    .line 24
    goto :goto_2

    .line 25
    :cond_1
    :goto_1
    const/4 v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :goto_2
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 28
    .line 29
    iget-boolean v2, v1, Lv/b0;->g:Z

    .line 30
    .line 31
    if-eq v11, v2, :cond_2

    .line 32
    .line 33
    new-instance v2, Lv/b0;

    .line 34
    .line 35
    iget-object v3, v1, Lv/b0;->a:Lo/O;

    .line 36
    .line 37
    iget-object v4, v1, Lv/b0;->b:LL/C;

    .line 38
    .line 39
    iget-wide v5, v1, Lv/b0;->c:J

    .line 40
    .line 41
    iget-wide v7, v1, Lv/b0;->d:J

    .line 42
    .line 43
    iget v9, v1, Lv/b0;->e:I

    .line 44
    .line 45
    iget-object v10, v1, Lv/b0;->f:Lv/m;

    .line 46
    .line 47
    iget-object v12, v1, Lv/b0;->h:LL/k0;

    .line 48
    .line 49
    iget-object v13, v1, Lv/b0;->i:LO/x;

    .line 50
    .line 51
    iget-object v14, v1, Lv/b0;->j:Ljava/util/List;

    .line 52
    .line 53
    iget-object v15, v1, Lv/b0;->k:LL/C;

    .line 54
    .line 55
    move-object/from16 v16, v2

    .line 56
    .line 57
    iget-boolean v2, v1, Lv/b0;->l:Z

    .line 58
    .line 59
    move/from16 v17, v2

    .line 60
    .line 61
    iget v2, v1, Lv/b0;->m:I

    .line 62
    .line 63
    move/from16 v18, v2

    .line 64
    .line 65
    iget v2, v1, Lv/b0;->n:I

    .line 66
    .line 67
    move/from16 v19, v2

    .line 68
    .line 69
    iget-object v2, v1, Lv/b0;->o:Lo/F;

    .line 70
    .line 71
    move-object/from16 v21, v2

    .line 72
    .line 73
    move-object/from16 v20, v3

    .line 74
    .line 75
    iget-wide v2, v1, Lv/b0;->q:J

    .line 76
    .line 77
    move-wide/from16 v22, v2

    .line 78
    .line 79
    iget-wide v2, v1, Lv/b0;->r:J

    .line 80
    .line 81
    move-wide/from16 v24, v2

    .line 82
    .line 83
    iget-wide v2, v1, Lv/b0;->s:J

    .line 84
    .line 85
    move-wide/from16 v26, v2

    .line 86
    .line 87
    iget-wide v2, v1, Lv/b0;->t:J

    .line 88
    .line 89
    iget-boolean v1, v1, Lv/b0;->p:Z

    .line 90
    .line 91
    move/from16 v28, v1

    .line 92
    .line 93
    move-wide/from16 v29, v2

    .line 94
    .line 95
    move-object/from16 v2, v16

    .line 96
    .line 97
    move/from16 v16, v17

    .line 98
    .line 99
    move/from16 v17, v18

    .line 100
    .line 101
    move/from16 v18, v19

    .line 102
    .line 103
    move-object/from16 v3, v20

    .line 104
    .line 105
    move-object/from16 v19, v21

    .line 106
    .line 107
    move-wide/from16 v20, v22

    .line 108
    .line 109
    move-wide/from16 v22, v24

    .line 110
    .line 111
    move-wide/from16 v24, v26

    .line 112
    .line 113
    move-wide/from16 v26, v29

    .line 114
    .line 115
    invoke-direct/range {v2 .. v28}, Lv/b0;-><init>(Lo/O;LL/C;JJILv/m;ZLL/k0;LO/x;Ljava/util/List;LL/C;ZIILo/F;JJJJZ)V

    .line 116
    .line 117
    .line 118
    iput-object v2, v0, Lv/J;->J:Lv/b0;

    .line 119
    .line 120
    :cond_2
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "Playback error"

    .line 6
    .line 7
    const-string v3, "ExoPlayerImplInternal"

    .line 8
    .line 9
    const/16 v4, 0x3e8

    .line 10
    .line 11
    const/4 v11, 0x0

    .line 12
    const/4 v12, 0x1

    .line 13
    :try_start_0
    iget v5, v0, Landroid/os/Message;->what:I

    .line 14
    .line 15
    packed-switch v5, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    :pswitch_0
    return v11

    .line 19
    :pswitch_1
    invoke-virtual {v1}, Lv/J;->A()V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_4

    .line 23
    .line 24
    :catch_0
    move-exception v0

    .line 25
    goto/16 :goto_5

    .line 26
    .line 27
    :catch_1
    move-exception v0

    .line 28
    goto/16 :goto_6

    .line 29
    .line 30
    :catch_2
    move-exception v0

    .line 31
    goto/16 :goto_7

    .line 32
    .line 33
    :catch_3
    move-exception v0

    .line 34
    goto/16 :goto_8

    .line 35
    .line 36
    :catch_4
    move-exception v0

    .line 37
    goto/16 :goto_9

    .line 38
    .line 39
    :catch_5
    move-exception v0

    .line 40
    goto/16 :goto_c

    .line 41
    .line 42
    :catch_6
    move-exception v0

    .line 43
    goto/16 :goto_d

    .line 44
    .line 45
    :pswitch_2
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Lv/o;

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Lv/J;->X(Lv/o;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_4

    .line 53
    .line 54
    :pswitch_3
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 55
    .line 56
    iget v6, v0, Landroid/os/Message;->arg2:I

    .line 57
    .line 58
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Ljava/util/List;

    .line 61
    .line 62
    invoke-virtual {v1, v5, v6, v0}, Lv/J;->j0(IILjava/util/List;)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_4

    .line 66
    .line 67
    :pswitch_4
    invoke-virtual {v1}, Lv/J;->E()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v12}, Lv/J;->M(Z)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_4

    .line 74
    .line 75
    :pswitch_5
    invoke-virtual {v1}, Lv/J;->E()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v12}, Lv/J;->M(Z)V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_4

    .line 82
    .line 83
    :pswitch_6
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 84
    .line 85
    if-eqz v0, :cond_0

    .line 86
    .line 87
    move v0, v12

    .line 88
    goto :goto_0

    .line 89
    :cond_0
    move v0, v11

    .line 90
    :goto_0
    invoke-virtual {v1, v0}, Lv/J;->U(Z)V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_4

    .line 94
    .line 95
    :pswitch_7
    invoke-virtual {v1}, Lv/J;->y()V

    .line 96
    .line 97
    .line 98
    goto/16 :goto_4

    .line 99
    .line 100
    :pswitch_8
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v0, LL/f0;

    .line 103
    .line 104
    invoke-virtual {v1, v0}, Lv/J;->a0(LL/f0;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_4

    .line 108
    .line 109
    :pswitch_9
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 110
    .line 111
    iget v6, v0, Landroid/os/Message;->arg2:I

    .line 112
    .line 113
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v0, LL/f0;

    .line 116
    .line 117
    invoke-virtual {v1, v5, v6, v0}, Lv/J;->D(IILL/f0;)V

    .line 118
    .line 119
    .line 120
    goto/16 :goto_4

    .line 121
    .line 122
    :pswitch_a
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 123
    .line 124
    invoke-static {v0}, LB/z;->m(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1}, Lv/J;->z()V

    .line 128
    .line 129
    .line 130
    const/4 v0, 0x0

    .line 131
    throw v0

    .line 132
    :pswitch_b
    iget-object v5, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v5, Lv/F;

    .line 135
    .line 136
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 137
    .line 138
    invoke-virtual {v1, v5, v0}, Lv/J;->b(Lv/F;I)V

    .line 139
    .line 140
    .line 141
    goto/16 :goto_4

    .line 142
    .line 143
    :pswitch_c
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v0, Lv/F;

    .line 146
    .line 147
    invoke-virtual {v1, v0}, Lv/J;->T(Lv/F;)V

    .line 148
    .line 149
    .line 150
    goto/16 :goto_4

    .line 151
    .line 152
    :pswitch_d
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v0, Lo/F;

    .line 155
    .line 156
    iget v5, v0, Lo/F;->a:F

    .line 157
    .line 158
    invoke-virtual {v1, v0, v5, v12, v11}, Lv/J;->n(Lo/F;FZZ)V

    .line 159
    .line 160
    .line 161
    goto/16 :goto_4

    .line 162
    .line 163
    :pswitch_e
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v0, Lv/e0;

    .line 166
    .line 167
    invoke-virtual {v1, v0}, Lv/J;->Q(Lv/e0;)V

    .line 168
    .line 169
    .line 170
    goto/16 :goto_4

    .line 171
    .line 172
    :pswitch_f
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v0, Lv/e0;

    .line 175
    .line 176
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1, v0}, Lv/J;->P(Lv/e0;)V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_4

    .line 183
    .line 184
    :pswitch_10
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 185
    .line 186
    if-eqz v5, :cond_1

    .line 187
    .line 188
    move v5, v12

    .line 189
    goto :goto_1

    .line 190
    :cond_1
    move v5, v11

    .line 191
    :goto_1
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 194
    .line 195
    invoke-virtual {v1, v5, v0}, Lv/J;->S(ZLjava/util/concurrent/atomic/AtomicBoolean;)V

    .line 196
    .line 197
    .line 198
    goto :goto_4

    .line 199
    :pswitch_11
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 200
    .line 201
    if-eqz v0, :cond_2

    .line 202
    .line 203
    move v0, v12

    .line 204
    goto :goto_2

    .line 205
    :cond_2
    move v0, v11

    .line 206
    :goto_2
    invoke-virtual {v1, v0}, Lv/J;->Z(Z)V

    .line 207
    .line 208
    .line 209
    goto :goto_4

    .line 210
    :pswitch_12
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 211
    .line 212
    invoke-virtual {v1, v0}, Lv/J;->Y(I)V

    .line 213
    .line 214
    .line 215
    goto :goto_4

    .line 216
    :pswitch_13
    invoke-virtual {v1}, Lv/J;->E()V

    .line 217
    .line 218
    .line 219
    goto :goto_4

    .line 220
    :pswitch_14
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast v0, LL/A;

    .line 223
    .line 224
    invoke-virtual {v1, v0}, Lv/J;->i(LL/A;)V

    .line 225
    .line 226
    .line 227
    goto :goto_4

    .line 228
    :pswitch_15
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast v0, LL/A;

    .line 231
    .line 232
    invoke-virtual {v1, v0}, Lv/J;->m(LL/A;)V

    .line 233
    .line 234
    .line 235
    goto :goto_4

    .line 236
    :pswitch_16
    invoke-virtual {v1}, Lv/J;->B()V

    .line 237
    .line 238
    .line 239
    return v12

    .line 240
    :pswitch_17
    invoke-virtual {v1, v11, v12}, Lv/J;->f0(ZZ)V

    .line 241
    .line 242
    .line 243
    goto :goto_4

    .line 244
    :pswitch_18
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast v0, Lv/h0;

    .line 247
    .line 248
    iput-object v0, v1, Lv/J;->I:Lv/h0;

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :pswitch_19
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v0, Lo/F;

    .line 254
    .line 255
    invoke-virtual {v1, v0}, Lv/J;->W(Lo/F;)V

    .line 256
    .line 257
    .line 258
    goto :goto_4

    .line 259
    :pswitch_1a
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 260
    .line 261
    check-cast v0, Lv/I;

    .line 262
    .line 263
    invoke-virtual {v1, v0}, Lv/J;->N(Lv/I;)V

    .line 264
    .line 265
    .line 266
    goto :goto_4

    .line 267
    :pswitch_1b
    invoke-virtual {v1}, Lv/J;->d()V

    .line 268
    .line 269
    .line 270
    goto :goto_4

    .line 271
    :pswitch_1c
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 272
    .line 273
    if-eqz v5, :cond_3

    .line 274
    .line 275
    move v5, v12

    .line 276
    goto :goto_3

    .line 277
    :cond_3
    move v5, v11

    .line 278
    :goto_3
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 279
    .line 280
    shr-int/lit8 v6, v0, 0x4

    .line 281
    .line 282
    and-int/lit8 v0, v0, 0xf

    .line 283
    .line 284
    invoke-virtual {v1, v5, v6, v12, v0}, Lv/J;->V(ZIZI)V
    :try_end_0
    .catch Lv/m; {:try_start_0 .. :try_end_0} :catch_6
    .catch LA/d; {:try_start_0 .. :try_end_0} :catch_5
    .catch Lo/D; {:try_start_0 .. :try_end_0} :catch_4
    .catch Lt/i; {:try_start_0 .. :try_end_0} :catch_3
    .catch LL/b; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 285
    .line 286
    .line 287
    :goto_4
    move v3, v12

    .line 288
    goto/16 :goto_11

    .line 289
    .line 290
    :goto_5
    instance-of v5, v0, Ljava/lang/IllegalStateException;

    .line 291
    .line 292
    if-nez v5, :cond_4

    .line 293
    .line 294
    instance-of v5, v0, Ljava/lang/IllegalArgumentException;

    .line 295
    .line 296
    if-eqz v5, :cond_5

    .line 297
    .line 298
    :cond_4
    const/16 v4, 0x3ec

    .line 299
    .line 300
    :cond_5
    new-instance v5, Lv/m;

    .line 301
    .line 302
    const/4 v6, 0x2

    .line 303
    invoke-direct {v5, v6, v0, v4}, Lv/m;-><init>(ILjava/lang/Exception;I)V

    .line 304
    .line 305
    .line 306
    invoke-static {v3, v2, v5}, Lr/k;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v1, v12, v11}, Lv/J;->f0(ZZ)V

    .line 310
    .line 311
    .line 312
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 313
    .line 314
    invoke-virtual {v0, v5}, Lv/b0;->e(Lv/m;)Lv/b0;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    iput-object v0, v1, Lv/J;->J:Lv/b0;

    .line 319
    .line 320
    goto :goto_4

    .line 321
    :goto_6
    const/16 v2, 0x7d0

    .line 322
    .line 323
    invoke-virtual {v1, v0, v2}, Lv/J;->j(Ljava/io/IOException;I)V

    .line 324
    .line 325
    .line 326
    goto :goto_4

    .line 327
    :goto_7
    const/16 v2, 0x3ea

    .line 328
    .line 329
    invoke-virtual {v1, v0, v2}, Lv/J;->j(Ljava/io/IOException;I)V

    .line 330
    .line 331
    .line 332
    goto :goto_4

    .line 333
    :goto_8
    iget v2, v0, Lt/i;->j:I

    .line 334
    .line 335
    invoke-virtual {v1, v0, v2}, Lv/J;->j(Ljava/io/IOException;I)V

    .line 336
    .line 337
    .line 338
    goto :goto_4

    .line 339
    :goto_9
    iget-boolean v2, v0, Lo/D;->j:Z

    .line 340
    .line 341
    iget v3, v0, Lo/D;->k:I

    .line 342
    .line 343
    if-ne v3, v12, :cond_7

    .line 344
    .line 345
    if-eqz v2, :cond_6

    .line 346
    .line 347
    const/16 v2, 0xbb9

    .line 348
    .line 349
    :goto_a
    move v4, v2

    .line 350
    goto :goto_b

    .line 351
    :cond_6
    const/16 v2, 0xbbb

    .line 352
    .line 353
    goto :goto_a

    .line 354
    :cond_7
    const/4 v5, 0x4

    .line 355
    if-ne v3, v5, :cond_9

    .line 356
    .line 357
    if-eqz v2, :cond_8

    .line 358
    .line 359
    const/16 v2, 0xbba

    .line 360
    .line 361
    goto :goto_a

    .line 362
    :cond_8
    const/16 v2, 0xbbc

    .line 363
    .line 364
    goto :goto_a

    .line 365
    :cond_9
    :goto_b
    invoke-virtual {v1, v0, v4}, Lv/J;->j(Ljava/io/IOException;I)V

    .line 366
    .line 367
    .line 368
    goto :goto_4

    .line 369
    :goto_c
    iget v2, v0, LA/d;->j:I

    .line 370
    .line 371
    invoke-virtual {v1, v0, v2}, Lv/J;->j(Ljava/io/IOException;I)V

    .line 372
    .line 373
    .line 374
    goto :goto_4

    .line 375
    :goto_d
    iget v4, v0, Lv/m;->l:I

    .line 376
    .line 377
    iget-object v5, v1, Lv/J;->B:Lv/Q;

    .line 378
    .line 379
    if-ne v4, v12, :cond_a

    .line 380
    .line 381
    iget-object v4, v5, Lv/Q;->j:Lv/O;

    .line 382
    .line 383
    if-eqz v4, :cond_a

    .line 384
    .line 385
    iget-object v4, v4, Lv/O;->g:Lv/P;

    .line 386
    .line 387
    iget-object v4, v4, Lv/P;->a:LL/C;

    .line 388
    .line 389
    new-instance v13, Lv/m;

    .line 390
    .line 391
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v14

    .line 395
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 396
    .line 397
    .line 398
    move-result-object v15

    .line 399
    iget-wide v6, v0, Lo/E;->k:J

    .line 400
    .line 401
    iget-boolean v8, v0, Lv/m;->r:Z

    .line 402
    .line 403
    iget v9, v0, Lo/E;->j:I

    .line 404
    .line 405
    iget v10, v0, Lv/m;->l:I

    .line 406
    .line 407
    iget-object v11, v0, Lv/m;->m:Ljava/lang/String;

    .line 408
    .line 409
    iget v12, v0, Lv/m;->n:I

    .line 410
    .line 411
    move-object/from16 v22, v4

    .line 412
    .line 413
    iget-object v4, v0, Lv/m;->o:Lo/n;

    .line 414
    .line 415
    iget v0, v0, Lv/m;->p:I

    .line 416
    .line 417
    move/from16 v21, v0

    .line 418
    .line 419
    move-object/from16 v20, v4

    .line 420
    .line 421
    move-wide/from16 v23, v6

    .line 422
    .line 423
    move/from16 v25, v8

    .line 424
    .line 425
    move/from16 v16, v9

    .line 426
    .line 427
    move/from16 v17, v10

    .line 428
    .line 429
    move-object/from16 v18, v11

    .line 430
    .line 431
    move/from16 v19, v12

    .line 432
    .line 433
    invoke-direct/range {v13 .. v25}, Lv/m;-><init>(Ljava/lang/String;Ljava/lang/Throwable;IILjava/lang/String;ILo/n;ILL/C;JZ)V

    .line 434
    .line 435
    .line 436
    move-object v0, v13

    .line 437
    :cond_a
    iget-boolean v4, v0, Lv/m;->r:Z

    .line 438
    .line 439
    if-eqz v4, :cond_d

    .line 440
    .line 441
    iget-object v4, v1, Lv/J;->c0:Lv/m;

    .line 442
    .line 443
    if-eqz v4, :cond_b

    .line 444
    .line 445
    const/16 v4, 0x138c

    .line 446
    .line 447
    iget v6, v0, Lo/E;->j:I

    .line 448
    .line 449
    if-eq v6, v4, :cond_b

    .line 450
    .line 451
    const/16 v4, 0x138b

    .line 452
    .line 453
    if-ne v6, v4, :cond_d

    .line 454
    .line 455
    :cond_b
    const-string v2, "Recoverable renderer error"

    .line 456
    .line 457
    invoke-static {v3, v2, v0}, Lr/k;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 458
    .line 459
    .line 460
    iget-object v2, v1, Lv/J;->c0:Lv/m;

    .line 461
    .line 462
    if-eqz v2, :cond_c

    .line 463
    .line 464
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 465
    .line 466
    .line 467
    iget-object v0, v1, Lv/J;->c0:Lv/m;

    .line 468
    .line 469
    goto :goto_e

    .line 470
    :cond_c
    iput-object v0, v1, Lv/J;->c0:Lv/m;

    .line 471
    .line 472
    :goto_e
    const/16 v2, 0x19

    .line 473
    .line 474
    iget-object v3, v1, Lv/J;->r:Lr/s;

    .line 475
    .line 476
    invoke-virtual {v3, v2, v0}, Lr/s;->a(ILjava/lang/Object;)Lr/r;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    iget-object v2, v3, Lr/s;->a:Landroid/os/Handler;

    .line 481
    .line 482
    iget-object v3, v0, Lr/r;->a:Landroid/os/Message;

    .line 483
    .line 484
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 485
    .line 486
    .line 487
    invoke-virtual {v2, v3}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 488
    .line 489
    .line 490
    invoke-virtual {v0}, Lr/r;->a()V

    .line 491
    .line 492
    .line 493
    const/4 v3, 0x1

    .line 494
    goto :goto_11

    .line 495
    :cond_d
    iget-object v4, v1, Lv/J;->c0:Lv/m;

    .line 496
    .line 497
    if-eqz v4, :cond_e

    .line 498
    .line 499
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 500
    .line 501
    .line 502
    iget-object v0, v1, Lv/J;->c0:Lv/m;

    .line 503
    .line 504
    :cond_e
    invoke-static {v3, v2, v0}, Lr/k;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 505
    .line 506
    .line 507
    iget v2, v0, Lv/m;->l:I

    .line 508
    .line 509
    const/4 v3, 0x1

    .line 510
    if-ne v2, v3, :cond_11

    .line 511
    .line 512
    iget-object v2, v5, Lv/Q;->i:Lv/O;

    .line 513
    .line 514
    iget-object v3, v5, Lv/Q;->j:Lv/O;

    .line 515
    .line 516
    if-eq v2, v3, :cond_10

    .line 517
    .line 518
    :goto_f
    iget-object v2, v5, Lv/Q;->i:Lv/O;

    .line 519
    .line 520
    iget-object v3, v5, Lv/Q;->j:Lv/O;

    .line 521
    .line 522
    if-eq v2, v3, :cond_f

    .line 523
    .line 524
    invoke-virtual {v5}, Lv/Q;->a()Lv/O;

    .line 525
    .line 526
    .line 527
    goto :goto_f

    .line 528
    :cond_f
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 529
    .line 530
    .line 531
    invoke-virtual {v1}, Lv/J;->v()V

    .line 532
    .line 533
    .line 534
    iget-object v2, v2, Lv/O;->g:Lv/P;

    .line 535
    .line 536
    iget-object v3, v2, Lv/P;->a:LL/C;

    .line 537
    .line 538
    move-object v5, v3

    .line 539
    iget-wide v3, v2, Lv/P;->b:J

    .line 540
    .line 541
    iget-wide v6, v2, Lv/P;->c:J

    .line 542
    .line 543
    const/4 v9, 0x1

    .line 544
    const/4 v10, 0x0

    .line 545
    move-object v2, v5

    .line 546
    move-wide v5, v6

    .line 547
    move-wide v7, v3

    .line 548
    invoke-virtual/range {v1 .. v10}, Lv/J;->o(LL/C;JJJZI)Lv/b0;

    .line 549
    .line 550
    .line 551
    move-result-object v2

    .line 552
    iput-object v2, v1, Lv/J;->J:Lv/b0;

    .line 553
    .line 554
    :cond_10
    const/4 v2, 0x0

    .line 555
    const/4 v3, 0x1

    .line 556
    goto :goto_10

    .line 557
    :cond_11
    const/4 v2, 0x0

    .line 558
    :goto_10
    invoke-virtual {v1, v3, v2}, Lv/J;->f0(ZZ)V

    .line 559
    .line 560
    .line 561
    iget-object v2, v1, Lv/J;->J:Lv/b0;

    .line 562
    .line 563
    invoke-virtual {v2, v0}, Lv/b0;->e(Lv/m;)Lv/b0;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    iput-object v0, v1, Lv/J;->J:Lv/b0;

    .line 568
    .line 569
    :goto_11
    invoke-virtual {v1}, Lv/J;->v()V

    .line 570
    .line 571
    .line 572
    return v3

    .line 573
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final i(LL/A;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 2
    .line 3
    iget-object v1, v0, Lv/Q;->k:Lv/O;

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    iget-object v2, v1, Lv/O;->a:Ljava/lang/Object;

    .line 8
    .line 9
    if-ne v2, p1, :cond_2

    .line 10
    .line 11
    iget-wide v2, p0, Lv/J;->Y:J

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object p1, v1, Lv/O;->m:Lv/O;

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    invoke-static {p1}, Lr/k;->g(Z)V

    .line 23
    .line 24
    .line 25
    iget-boolean p1, v1, Lv/O;->e:Z

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p1, v1, Lv/O;->a:Ljava/lang/Object;

    .line 30
    .line 31
    iget-wide v0, v1, Lv/O;->p:J

    .line 32
    .line 33
    sub-long/2addr v2, v0

    .line 34
    invoke-interface {p1, v2, v3}, LL/e0;->v(J)V

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-virtual {p0}, Lv/J;->t()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    iget-object v0, v0, Lv/Q;->l:Lv/O;

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    iget-object v0, v0, Lv/O;->a:Ljava/lang/Object;

    .line 46
    .line 47
    if-ne v0, p1, :cond_3

    .line 48
    .line 49
    invoke-virtual {p0}, Lv/J;->u()V

    .line 50
    .line 51
    .line 52
    :cond_3
    return-void
.end method

.method public final i0(LO/x;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 2
    .line 3
    iget-object v0, v0, Lv/Q;->k:Lv/O;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lv/O;->d()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual {p0, v1, v2}, Lv/J;->h(J)J

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lv/J;->J:Lv/b0;

    .line 16
    .line 17
    iget-object v1, v1, Lv/b0;->a:Lo/O;

    .line 18
    .line 19
    iget-object v0, v0, Lv/O;->g:Lv/P;

    .line 20
    .line 21
    iget-object v0, v0, Lv/P;->a:LL/C;

    .line 22
    .line 23
    invoke-virtual {p0, v1, v0}, Lv/J;->d0(Lo/O;LL/C;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lv/J;->D:Lv/i;

    .line 30
    .line 31
    iget-wide v0, v0, Lv/i;->h:J

    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, Lv/J;->J:Lv/b0;

    .line 34
    .line 35
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 36
    .line 37
    iget-object v0, p0, Lv/J;->x:Lb1/g;

    .line 38
    .line 39
    invoke-virtual {v0}, Lb1/g;->d()Lo/F;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget v0, v0, Lo/F;->a:F

    .line 44
    .line 45
    iget-object v0, p0, Lv/J;->J:Lv/b0;

    .line 46
    .line 47
    iget-boolean v0, v0, Lv/b0;->l:Z

    .line 48
    .line 49
    iget-object p1, p1, LO/x;->c:[LO/t;

    .line 50
    .line 51
    iget-object v0, p0, Lv/J;->p:Lv/k;

    .line 52
    .line 53
    iget-object v1, v0, Lv/k;->h:Ljava/util/HashMap;

    .line 54
    .line 55
    iget-object v2, p0, Lv/J;->F:Lw/j;

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Lv/j;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    iget v2, v0, Lv/k;->f:I

    .line 67
    .line 68
    const/4 v3, -0x1

    .line 69
    if-ne v2, v3, :cond_3

    .line 70
    .line 71
    array-length v2, p1

    .line 72
    const/4 v3, 0x0

    .line 73
    move v4, v3

    .line 74
    move v5, v4

    .line 75
    :goto_0
    const/high16 v6, 0xc80000

    .line 76
    .line 77
    if-ge v4, v2, :cond_2

    .line 78
    .line 79
    aget-object v7, p1, v4

    .line 80
    .line 81
    if-eqz v7, :cond_1

    .line 82
    .line 83
    invoke-interface {v7}, LO/t;->l()Lo/P;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    iget v7, v7, Lo/P;->c:I

    .line 88
    .line 89
    const/high16 v8, 0x20000

    .line 90
    .line 91
    packed-switch v7, :pswitch_data_0

    .line 92
    .line 93
    .line 94
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 95
    .line 96
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 97
    .line 98
    .line 99
    throw p1

    .line 100
    :pswitch_0
    move v6, v8

    .line 101
    goto :goto_1

    .line 102
    :pswitch_1
    const/high16 v6, 0x7d00000

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :pswitch_2
    const/high16 v6, 0x89a0000

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :pswitch_3
    move v6, v3

    .line 109
    :goto_1
    :pswitch_4
    add-int/2addr v5, v6

    .line 110
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_2
    invoke-static {v6, v5}, Ljava/lang/Math;->max(II)I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    :cond_3
    iput v2, v1, Lv/j;->b:I

    .line 118
    .line 119
    invoke-virtual {v0}, Lv/k;->d()V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :pswitch_data_0
    .packed-switch -0x2
        :pswitch_3
        :pswitch_4
        :pswitch_2
        :pswitch_4
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final j(Ljava/io/IOException;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lv/m;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    move-object/from16 v3, p1

    .line 7
    .line 8
    move/from16 v4, p2

    .line 9
    .line 10
    invoke-direct {v1, v2, v3, v4}, Lv/m;-><init>(ILjava/lang/Exception;I)V

    .line 11
    .line 12
    .line 13
    iget-object v3, v0, Lv/J;->B:Lv/Q;

    .line 14
    .line 15
    iget-object v3, v3, Lv/Q;->i:Lv/O;

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    iget-object v3, v3, Lv/O;->g:Lv/P;

    .line 20
    .line 21
    iget-object v13, v3, Lv/P;->a:LL/C;

    .line 22
    .line 23
    new-instance v4, Lv/m;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    iget-wide v14, v1, Lo/E;->k:J

    .line 34
    .line 35
    iget-boolean v3, v1, Lv/m;->r:Z

    .line 36
    .line 37
    iget v7, v1, Lo/E;->j:I

    .line 38
    .line 39
    iget v8, v1, Lv/m;->l:I

    .line 40
    .line 41
    iget-object v9, v1, Lv/m;->m:Ljava/lang/String;

    .line 42
    .line 43
    iget v10, v1, Lv/m;->n:I

    .line 44
    .line 45
    iget-object v11, v1, Lv/m;->o:Lo/n;

    .line 46
    .line 47
    iget v12, v1, Lv/m;->p:I

    .line 48
    .line 49
    move/from16 v16, v3

    .line 50
    .line 51
    invoke-direct/range {v4 .. v16}, Lv/m;-><init>(Ljava/lang/String;Ljava/lang/Throwable;IILjava/lang/String;ILo/n;ILL/C;JZ)V

    .line 52
    .line 53
    .line 54
    move-object v1, v4

    .line 55
    :cond_0
    const-string v3, "ExoPlayerImplInternal"

    .line 56
    .line 57
    const-string v4, "Playback error"

    .line 58
    .line 59
    invoke-static {v3, v4, v1}, Lr/k;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v2, v2}, Lv/J;->f0(ZZ)V

    .line 63
    .line 64
    .line 65
    iget-object v2, v0, Lv/J;->J:Lv/b0;

    .line 66
    .line 67
    invoke-virtual {v2, v1}, Lv/b0;->e(Lv/m;)Lv/b0;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iput-object v1, v0, Lv/J;->J:Lv/b0;

    .line 72
    .line 73
    return-void
.end method

.method public final j0(IILjava/util/List;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lv/J;->K:Lv/G;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lv/G;->c(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lv/J;->C:Lv/a0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v2, v0, Lv/a0;->b:Ljava/util/ArrayList;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    if-ltz p1, :cond_0

    .line 16
    .line 17
    if-gt p1, p2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-gt p2, v4, :cond_0

    .line 24
    .line 25
    move v4, v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v4, v3

    .line 28
    :goto_0
    invoke-static {v4}, Lr/k;->c(Z)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    sub-int v5, p2, p1

    .line 36
    .line 37
    if-ne v4, v5, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v1, v3

    .line 41
    :goto_1
    invoke-static {v1}, Lr/k;->c(Z)V

    .line 42
    .line 43
    .line 44
    move v1, p1

    .line 45
    :goto_2
    if-ge v1, p2, :cond_2

    .line 46
    .line 47
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Lv/Z;

    .line 52
    .line 53
    iget-object v4, v4, Lv/Z;->a:LL/y;

    .line 54
    .line 55
    sub-int v5, v1, p1

    .line 56
    .line 57
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Lo/w;

    .line 62
    .line 63
    invoke-virtual {v4, v5}, LL/y;->v(Lo/w;)V

    .line 64
    .line 65
    .line 66
    add-int/lit8 v1, v1, 0x1

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    invoke-virtual {v0}, Lv/a0;->b()Lo/O;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p0, p1, v3}, Lv/J;->l(Lo/O;Z)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final k(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 2
    .line 3
    iget-object v0, v0, Lv/Q;->k:Lv/O;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lv/J;->J:Lv/b0;

    .line 8
    .line 9
    iget-object v1, v1, Lv/b0;->b:LL/C;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, v0, Lv/O;->g:Lv/P;

    .line 13
    .line 14
    iget-object v1, v1, Lv/P;->a:LL/C;

    .line 15
    .line 16
    :goto_0
    iget-object v2, p0, Lv/J;->J:Lv/b0;

    .line 17
    .line 18
    iget-object v2, v2, Lv/b0;->k:LL/C;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, LL/C;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget-object v3, p0, Lv/J;->J:Lv/b0;

    .line 27
    .line 28
    invoke-virtual {v3, v1}, Lv/b0;->b(LL/C;)Lv/b0;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v1, p0, Lv/J;->J:Lv/b0;

    .line 33
    .line 34
    :cond_1
    iget-object v1, p0, Lv/J;->J:Lv/b0;

    .line 35
    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    iget-wide v3, v1, Lv/b0;->s:J

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-virtual {v0}, Lv/O;->d()J

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    :goto_1
    iput-wide v3, v1, Lv/b0;->q:J

    .line 46
    .line 47
    iget-object v1, p0, Lv/J;->J:Lv/b0;

    .line 48
    .line 49
    iget-wide v3, v1, Lv/b0;->q:J

    .line 50
    .line 51
    invoke-virtual {p0, v3, v4}, Lv/J;->h(J)J

    .line 52
    .line 53
    .line 54
    move-result-wide v3

    .line 55
    iput-wide v3, v1, Lv/b0;->r:J

    .line 56
    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    :cond_3
    if-eqz v0, :cond_4

    .line 62
    .line 63
    iget-boolean p1, v0, Lv/O;->e:Z

    .line 64
    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    iget-object p1, v0, Lv/O;->o:LO/x;

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Lv/J;->i0(LO/x;)V

    .line 70
    .line 71
    .line 72
    :cond_4
    return-void
.end method

.method public final k0()V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lv/J;->B:Lv/Q;

    .line 4
    .line 5
    iget-object v1, v1, Lv/Q;->i:Lv/O;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_d

    .line 10
    .line 11
    :cond_0
    iget-boolean v2, v1, Lv/O;->e:Z

    .line 12
    .line 13
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    iget-object v2, v1, Lv/O;->a:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-interface {v2}, LL/A;->h()J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move-wide v2, v10

    .line 28
    :goto_0
    cmp-long v4, v2, v10

    .line 29
    .line 30
    const/4 v12, 0x2

    .line 31
    const/16 v13, 0x10

    .line 32
    .line 33
    const/4 v14, 0x1

    .line 34
    const/4 v15, 0x0

    .line 35
    if-eqz v4, :cond_3

    .line 36
    .line 37
    invoke-virtual {v1}, Lv/O;->g()Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_2

    .line 42
    .line 43
    iget-object v4, v0, Lv/J;->B:Lv/Q;

    .line 44
    .line 45
    invoke-virtual {v4, v1}, Lv/Q;->l(Lv/O;)Z

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v15}, Lv/J;->k(Z)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Lv/J;->t()V

    .line 52
    .line 53
    .line 54
    :cond_2
    invoke-virtual {v0, v2, v3}, Lv/J;->H(J)V

    .line 55
    .line 56
    .line 57
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 58
    .line 59
    iget-wide v4, v1, Lv/b0;->s:J

    .line 60
    .line 61
    cmp-long v1, v2, v4

    .line 62
    .line 63
    if-eqz v1, :cond_13

    .line 64
    .line 65
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 66
    .line 67
    iget-object v4, v1, Lv/b0;->b:LL/C;

    .line 68
    .line 69
    iget-wide v5, v1, Lv/b0;->c:J

    .line 70
    .line 71
    const/4 v8, 0x1

    .line 72
    const/4 v9, 0x5

    .line 73
    move-object v1, v4

    .line 74
    move-wide v4, v5

    .line 75
    move-wide v6, v2

    .line 76
    invoke-virtual/range {v0 .. v9}, Lv/J;->o(LL/C;JJJZI)Lv/b0;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iput-object v1, v0, Lv/J;->J:Lv/b0;

    .line 81
    .line 82
    goto/16 :goto_7

    .line 83
    .line 84
    :cond_3
    iget-object v2, v0, Lv/J;->x:Lb1/g;

    .line 85
    .line 86
    iget-object v3, v0, Lv/J;->B:Lv/Q;

    .line 87
    .line 88
    iget-object v3, v3, Lv/Q;->j:Lv/O;

    .line 89
    .line 90
    if-eq v1, v3, :cond_4

    .line 91
    .line 92
    move v3, v14

    .line 93
    goto :goto_1

    .line 94
    :cond_4
    move v3, v15

    .line 95
    :goto_1
    iget-object v4, v2, Lb1/g;->l:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v4, Lv/i0;

    .line 98
    .line 99
    iget-object v5, v2, Lb1/g;->n:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v5, Lv/f;

    .line 102
    .line 103
    if-eqz v5, :cond_9

    .line 104
    .line 105
    invoke-virtual {v5}, Lv/f;->l()Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-nez v5, :cond_9

    .line 110
    .line 111
    if-eqz v3, :cond_5

    .line 112
    .line 113
    iget-object v5, v2, Lb1/g;->n:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v5, Lv/f;

    .line 116
    .line 117
    iget v5, v5, Lv/f;->q:I

    .line 118
    .line 119
    if-ne v5, v12, :cond_9

    .line 120
    .line 121
    :cond_5
    iget-object v5, v2, Lb1/g;->n:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v5, Lv/f;

    .line 124
    .line 125
    invoke-virtual {v5}, Lv/f;->n()Z

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    if-nez v5, :cond_6

    .line 130
    .line 131
    if-nez v3, :cond_9

    .line 132
    .line 133
    iget-object v3, v2, Lb1/g;->n:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v3, Lv/f;

    .line 136
    .line 137
    invoke-virtual {v3}, Lv/f;->k()Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_6

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_6
    iget-object v3, v2, Lb1/g;->o:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v3, Lv/N;

    .line 147
    .line 148
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    invoke-interface {v3}, Lv/N;->e()J

    .line 152
    .line 153
    .line 154
    move-result-wide v5

    .line 155
    iget-boolean v7, v2, Lb1/g;->j:Z

    .line 156
    .line 157
    if-eqz v7, :cond_8

    .line 158
    .line 159
    invoke-virtual {v4}, Lv/i0;->e()J

    .line 160
    .line 161
    .line 162
    move-result-wide v7

    .line 163
    cmp-long v7, v5, v7

    .line 164
    .line 165
    if-gez v7, :cond_7

    .line 166
    .line 167
    iget-boolean v3, v4, Lv/i0;->k:Z

    .line 168
    .line 169
    if-eqz v3, :cond_a

    .line 170
    .line 171
    invoke-virtual {v4}, Lv/i0;->e()J

    .line 172
    .line 173
    .line 174
    move-result-wide v5

    .line 175
    invoke-virtual {v4, v5, v6}, Lv/i0;->b(J)V

    .line 176
    .line 177
    .line 178
    iput-boolean v15, v4, Lv/i0;->k:Z

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_7
    iput-boolean v15, v2, Lb1/g;->j:Z

    .line 182
    .line 183
    iget-boolean v7, v2, Lb1/g;->k:Z

    .line 184
    .line 185
    if-eqz v7, :cond_8

    .line 186
    .line 187
    invoke-virtual {v4}, Lv/i0;->f()V

    .line 188
    .line 189
    .line 190
    :cond_8
    invoke-virtual {v4, v5, v6}, Lv/i0;->b(J)V

    .line 191
    .line 192
    .line 193
    invoke-interface {v3}, Lv/N;->d()Lo/F;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    iget-object v5, v4, Lv/i0;->n:Lo/F;

    .line 198
    .line 199
    invoke-virtual {v3, v5}, Lo/F;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    if-nez v5, :cond_a

    .line 204
    .line 205
    invoke-virtual {v4, v3}, Lv/i0;->c(Lo/F;)V

    .line 206
    .line 207
    .line 208
    iget-object v4, v2, Lb1/g;->m:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v4, Lv/J;

    .line 211
    .line 212
    iget-object v4, v4, Lv/J;->r:Lr/s;

    .line 213
    .line 214
    invoke-virtual {v4, v13, v3}, Lr/s;->a(ILjava/lang/Object;)Lr/r;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    invoke-virtual {v3}, Lr/r;->b()V

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_9
    :goto_2
    iput-boolean v14, v2, Lb1/g;->j:Z

    .line 223
    .line 224
    iget-boolean v3, v2, Lb1/g;->k:Z

    .line 225
    .line 226
    if-eqz v3, :cond_a

    .line 227
    .line 228
    invoke-virtual {v4}, Lv/i0;->f()V

    .line 229
    .line 230
    .line 231
    :cond_a
    :goto_3
    invoke-virtual {v2}, Lb1/g;->e()J

    .line 232
    .line 233
    .line 234
    move-result-wide v2

    .line 235
    iput-wide v2, v0, Lv/J;->Y:J

    .line 236
    .line 237
    iget-wide v4, v1, Lv/O;->p:J

    .line 238
    .line 239
    sub-long/2addr v2, v4

    .line 240
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 241
    .line 242
    iget-wide v4, v1, Lv/b0;->s:J

    .line 243
    .line 244
    iget-object v1, v0, Lv/J;->y:Ljava/util/ArrayList;

    .line 245
    .line 246
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    if-nez v1, :cond_11

    .line 251
    .line 252
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 253
    .line 254
    iget-object v1, v1, Lv/b0;->b:LL/C;

    .line 255
    .line 256
    invoke-virtual {v1}, LL/C;->b()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-eqz v1, :cond_b

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_b
    iget-boolean v1, v0, Lv/J;->b0:Z

    .line 264
    .line 265
    if-eqz v1, :cond_c

    .line 266
    .line 267
    iput-boolean v15, v0, Lv/J;->b0:Z

    .line 268
    .line 269
    :cond_c
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 270
    .line 271
    iget-object v4, v1, Lv/b0;->a:Lo/O;

    .line 272
    .line 273
    iget-object v1, v1, Lv/b0;->b:LL/C;

    .line 274
    .line 275
    iget-object v1, v1, LL/C;->a:Ljava/lang/Object;

    .line 276
    .line 277
    invoke-virtual {v4, v1}, Lo/O;->b(Ljava/lang/Object;)I

    .line 278
    .line 279
    .line 280
    iget v1, v0, Lv/J;->a0:I

    .line 281
    .line 282
    iget-object v4, v0, Lv/J;->y:Ljava/util/ArrayList;

    .line 283
    .line 284
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 285
    .line 286
    .line 287
    move-result v4

    .line 288
    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    if-lez v1, :cond_e

    .line 293
    .line 294
    iget-object v4, v0, Lv/J;->y:Ljava/util/ArrayList;

    .line 295
    .line 296
    add-int/lit8 v5, v1, -0x1

    .line 297
    .line 298
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    if-nez v4, :cond_d

    .line 303
    .line 304
    goto :goto_4

    .line 305
    :cond_d
    new-instance v1, Ljava/lang/ClassCastException;

    .line 306
    .line 307
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 308
    .line 309
    .line 310
    throw v1

    .line 311
    :cond_e
    :goto_4
    iget-object v4, v0, Lv/J;->y:Ljava/util/ArrayList;

    .line 312
    .line 313
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 314
    .line 315
    .line 316
    move-result v4

    .line 317
    if-ge v1, v4, :cond_10

    .line 318
    .line 319
    iget-object v4, v0, Lv/J;->y:Ljava/util/ArrayList;

    .line 320
    .line 321
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    if-nez v4, :cond_f

    .line 326
    .line 327
    goto :goto_5

    .line 328
    :cond_f
    new-instance v1, Ljava/lang/ClassCastException;

    .line 329
    .line 330
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 331
    .line 332
    .line 333
    throw v1

    .line 334
    :cond_10
    :goto_5
    iput v1, v0, Lv/J;->a0:I

    .line 335
    .line 336
    :cond_11
    :goto_6
    iget-object v1, v0, Lv/J;->x:Lb1/g;

    .line 337
    .line 338
    invoke-virtual {v1}, Lb1/g;->a()Z

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    if-eqz v1, :cond_12

    .line 343
    .line 344
    iget-object v1, v0, Lv/J;->K:Lv/G;

    .line 345
    .line 346
    iget-boolean v1, v1, Lv/G;->c:Z

    .line 347
    .line 348
    xor-int/lit8 v8, v1, 0x1

    .line 349
    .line 350
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 351
    .line 352
    iget-object v4, v1, Lv/b0;->b:LL/C;

    .line 353
    .line 354
    iget-wide v5, v1, Lv/b0;->c:J

    .line 355
    .line 356
    const/4 v9, 0x6

    .line 357
    move-object v1, v4

    .line 358
    move-wide v4, v5

    .line 359
    move-wide v6, v2

    .line 360
    invoke-virtual/range {v0 .. v9}, Lv/J;->o(LL/C;JJJZI)Lv/b0;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    iput-object v1, v0, Lv/J;->J:Lv/b0;

    .line 365
    .line 366
    goto :goto_7

    .line 367
    :cond_12
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 368
    .line 369
    iput-wide v2, v1, Lv/b0;->s:J

    .line 370
    .line 371
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 372
    .line 373
    .line 374
    move-result-wide v2

    .line 375
    iput-wide v2, v1, Lv/b0;->t:J

    .line 376
    .line 377
    :cond_13
    :goto_7
    iget-object v1, v0, Lv/J;->B:Lv/Q;

    .line 378
    .line 379
    iget-object v1, v1, Lv/Q;->k:Lv/O;

    .line 380
    .line 381
    iget-object v2, v0, Lv/J;->J:Lv/b0;

    .line 382
    .line 383
    invoke-virtual {v1}, Lv/O;->d()J

    .line 384
    .line 385
    .line 386
    move-result-wide v3

    .line 387
    iput-wide v3, v2, Lv/b0;->q:J

    .line 388
    .line 389
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 390
    .line 391
    iget-wide v2, v1, Lv/b0;->q:J

    .line 392
    .line 393
    invoke-virtual {v0, v2, v3}, Lv/J;->h(J)J

    .line 394
    .line 395
    .line 396
    move-result-wide v2

    .line 397
    iput-wide v2, v1, Lv/b0;->r:J

    .line 398
    .line 399
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 400
    .line 401
    iget-boolean v2, v1, Lv/b0;->l:Z

    .line 402
    .line 403
    if-eqz v2, :cond_1d

    .line 404
    .line 405
    iget v2, v1, Lv/b0;->e:I

    .line 406
    .line 407
    const/4 v3, 0x3

    .line 408
    if-ne v2, v3, :cond_1d

    .line 409
    .line 410
    iget-object v2, v1, Lv/b0;->a:Lo/O;

    .line 411
    .line 412
    iget-object v1, v1, Lv/b0;->b:LL/C;

    .line 413
    .line 414
    invoke-virtual {v0, v2, v1}, Lv/J;->d0(Lo/O;LL/C;)Z

    .line 415
    .line 416
    .line 417
    move-result v1

    .line 418
    if-eqz v1, :cond_1d

    .line 419
    .line 420
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 421
    .line 422
    iget-object v2, v1, Lv/b0;->o:Lo/F;

    .line 423
    .line 424
    iget v2, v2, Lo/F;->a:F

    .line 425
    .line 426
    const/high16 v4, 0x3f800000    # 1.0f

    .line 427
    .line 428
    cmpl-float v2, v2, v4

    .line 429
    .line 430
    if-nez v2, :cond_1d

    .line 431
    .line 432
    iget-object v2, v0, Lv/J;->D:Lv/i;

    .line 433
    .line 434
    iget-object v5, v1, Lv/b0;->a:Lo/O;

    .line 435
    .line 436
    iget-object v6, v1, Lv/b0;->b:LL/C;

    .line 437
    .line 438
    iget-object v6, v6, LL/C;->a:Ljava/lang/Object;

    .line 439
    .line 440
    iget-wide v7, v1, Lv/b0;->s:J

    .line 441
    .line 442
    invoke-virtual {v0, v5, v6, v7, v8}, Lv/J;->f(Lo/O;Ljava/lang/Object;J)J

    .line 443
    .line 444
    .line 445
    move-result-wide v5

    .line 446
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 447
    .line 448
    iget-wide v7, v1, Lv/b0;->r:J

    .line 449
    .line 450
    move-wide/from16 v16, v10

    .line 451
    .line 452
    iget-wide v10, v2, Lv/i;->c:J

    .line 453
    .line 454
    cmp-long v1, v10, v16

    .line 455
    .line 456
    if-nez v1, :cond_14

    .line 457
    .line 458
    goto/16 :goto_c

    .line 459
    .line 460
    :cond_14
    sub-long v7, v5, v7

    .line 461
    .line 462
    iget-wide v9, v2, Lv/i;->m:J

    .line 463
    .line 464
    cmp-long v1, v9, v16

    .line 465
    .line 466
    if-nez v1, :cond_15

    .line 467
    .line 468
    iput-wide v7, v2, Lv/i;->m:J

    .line 469
    .line 470
    const-wide/16 v7, 0x0

    .line 471
    .line 472
    iput-wide v7, v2, Lv/i;->n:J

    .line 473
    .line 474
    goto :goto_8

    .line 475
    :cond_15
    long-to-float v1, v9

    .line 476
    const v9, 0x3f7fbe77    # 0.999f

    .line 477
    .line 478
    .line 479
    mul-float/2addr v1, v9

    .line 480
    long-to-float v10, v7

    .line 481
    const v11, 0x3a831200    # 9.999871E-4f

    .line 482
    .line 483
    .line 484
    mul-float/2addr v10, v11

    .line 485
    add-float/2addr v10, v1

    .line 486
    move v1, v9

    .line 487
    float-to-long v9, v10

    .line 488
    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 489
    .line 490
    .line 491
    move-result-wide v9

    .line 492
    iput-wide v9, v2, Lv/i;->m:J

    .line 493
    .line 494
    sub-long/2addr v7, v9

    .line 495
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(J)J

    .line 496
    .line 497
    .line 498
    move-result-wide v7

    .line 499
    iget-wide v9, v2, Lv/i;->n:J

    .line 500
    .line 501
    long-to-float v9, v9

    .line 502
    mul-float/2addr v9, v1

    .line 503
    long-to-float v1, v7

    .line 504
    mul-float/2addr v11, v1

    .line 505
    add-float/2addr v11, v9

    .line 506
    float-to-long v7, v11

    .line 507
    iput-wide v7, v2, Lv/i;->n:J

    .line 508
    .line 509
    :goto_8
    iget-wide v7, v2, Lv/i;->l:J

    .line 510
    .line 511
    cmp-long v1, v7, v16

    .line 512
    .line 513
    if-eqz v1, :cond_16

    .line 514
    .line 515
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 516
    .line 517
    .line 518
    move-result-wide v9

    .line 519
    const-wide/16 v18, 0x3e8

    .line 520
    .line 521
    iget-wide v7, v2, Lv/i;->l:J

    .line 522
    .line 523
    sub-long/2addr v9, v7

    .line 524
    cmp-long v1, v9, v18

    .line 525
    .line 526
    if-gez v1, :cond_17

    .line 527
    .line 528
    iget v4, v2, Lv/i;->k:F

    .line 529
    .line 530
    goto/16 :goto_c

    .line 531
    .line 532
    :cond_16
    const-wide/16 v18, 0x3e8

    .line 533
    .line 534
    :cond_17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 535
    .line 536
    .line 537
    move-result-wide v7

    .line 538
    iput-wide v7, v2, Lv/i;->l:J

    .line 539
    .line 540
    iget-wide v7, v2, Lv/i;->m:J

    .line 541
    .line 542
    const-wide/16 v20, 0x3

    .line 543
    .line 544
    iget-wide v9, v2, Lv/i;->n:J

    .line 545
    .line 546
    mul-long v9, v9, v20

    .line 547
    .line 548
    add-long v24, v9, v7

    .line 549
    .line 550
    iget-wide v7, v2, Lv/i;->h:J

    .line 551
    .line 552
    cmp-long v1, v7, v24

    .line 553
    .line 554
    if-lez v1, :cond_1a

    .line 555
    .line 556
    invoke-static/range {v18 .. v19}, Lr/w;->J(J)J

    .line 557
    .line 558
    .line 559
    move-result-wide v8

    .line 560
    iget v1, v2, Lv/i;->k:F

    .line 561
    .line 562
    sub-float/2addr v1, v4

    .line 563
    long-to-float v8, v8

    .line 564
    mul-float/2addr v1, v8

    .line 565
    float-to-long v9, v1

    .line 566
    iget v1, v2, Lv/i;->i:F

    .line 567
    .line 568
    sub-float/2addr v1, v4

    .line 569
    mul-float/2addr v1, v8

    .line 570
    const v11, 0x33d6bf95    # 1.0E-7f

    .line 571
    .line 572
    .line 573
    float-to-long v7, v1

    .line 574
    add-long/2addr v9, v7

    .line 575
    iget-wide v7, v2, Lv/i;->e:J

    .line 576
    .line 577
    move/from16 v18, v11

    .line 578
    .line 579
    move v1, v12

    .line 580
    iget-wide v11, v2, Lv/i;->h:J

    .line 581
    .line 582
    sub-long/2addr v11, v9

    .line 583
    new-array v9, v3, [J

    .line 584
    .line 585
    aput-wide v24, v9, v15

    .line 586
    .line 587
    aput-wide v7, v9, v14

    .line 588
    .line 589
    aput-wide v11, v9, v1

    .line 590
    .line 591
    aget-wide v7, v9, v15

    .line 592
    .line 593
    :goto_9
    if-ge v14, v3, :cond_19

    .line 594
    .line 595
    aget-wide v10, v9, v14

    .line 596
    .line 597
    cmp-long v1, v10, v7

    .line 598
    .line 599
    if-lez v1, :cond_18

    .line 600
    .line 601
    move-wide v7, v10

    .line 602
    :cond_18
    add-int/lit8 v14, v14, 0x1

    .line 603
    .line 604
    goto :goto_9

    .line 605
    :cond_19
    iput-wide v7, v2, Lv/i;->h:J

    .line 606
    .line 607
    goto :goto_a

    .line 608
    :cond_1a
    const v18, 0x33d6bf95    # 1.0E-7f

    .line 609
    .line 610
    .line 611
    iget v1, v2, Lv/i;->k:F

    .line 612
    .line 613
    sub-float/2addr v1, v4

    .line 614
    const/4 v3, 0x0

    .line 615
    invoke-static {v3, v1}, Ljava/lang/Math;->max(FF)F

    .line 616
    .line 617
    .line 618
    move-result v1

    .line 619
    div-float v1, v1, v18

    .line 620
    .line 621
    float-to-long v7, v1

    .line 622
    sub-long v20, v5, v7

    .line 623
    .line 624
    iget-wide v7, v2, Lv/i;->h:J

    .line 625
    .line 626
    move-wide/from16 v22, v7

    .line 627
    .line 628
    invoke-static/range {v20 .. v25}, Lr/w;->j(JJJ)J

    .line 629
    .line 630
    .line 631
    move-result-wide v7

    .line 632
    iput-wide v7, v2, Lv/i;->h:J

    .line 633
    .line 634
    iget-wide v9, v2, Lv/i;->g:J

    .line 635
    .line 636
    cmp-long v1, v9, v16

    .line 637
    .line 638
    if-eqz v1, :cond_1b

    .line 639
    .line 640
    cmp-long v1, v7, v9

    .line 641
    .line 642
    if-lez v1, :cond_1b

    .line 643
    .line 644
    iput-wide v9, v2, Lv/i;->h:J

    .line 645
    .line 646
    :cond_1b
    :goto_a
    iget-wide v7, v2, Lv/i;->h:J

    .line 647
    .line 648
    sub-long/2addr v5, v7

    .line 649
    invoke-static {v5, v6}, Ljava/lang/Math;->abs(J)J

    .line 650
    .line 651
    .line 652
    move-result-wide v7

    .line 653
    iget-wide v9, v2, Lv/i;->a:J

    .line 654
    .line 655
    cmp-long v1, v7, v9

    .line 656
    .line 657
    if-gez v1, :cond_1c

    .line 658
    .line 659
    iput v4, v2, Lv/i;->k:F

    .line 660
    .line 661
    goto :goto_b

    .line 662
    :cond_1c
    long-to-float v1, v5

    .line 663
    mul-float v7, v18, v1

    .line 664
    .line 665
    add-float/2addr v7, v4

    .line 666
    iget v1, v2, Lv/i;->j:F

    .line 667
    .line 668
    iget v3, v2, Lv/i;->i:F

    .line 669
    .line 670
    invoke-static {v7, v1, v3}, Lr/w;->h(FFF)F

    .line 671
    .line 672
    .line 673
    move-result v1

    .line 674
    iput v1, v2, Lv/i;->k:F

    .line 675
    .line 676
    :goto_b
    iget v4, v2, Lv/i;->k:F

    .line 677
    .line 678
    :goto_c
    iget-object v1, v0, Lv/J;->x:Lb1/g;

    .line 679
    .line 680
    invoke-virtual {v1}, Lb1/g;->d()Lo/F;

    .line 681
    .line 682
    .line 683
    move-result-object v1

    .line 684
    iget v1, v1, Lo/F;->a:F

    .line 685
    .line 686
    cmpl-float v1, v1, v4

    .line 687
    .line 688
    if-eqz v1, :cond_1d

    .line 689
    .line 690
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 691
    .line 692
    iget-object v1, v1, Lv/b0;->o:Lo/F;

    .line 693
    .line 694
    new-instance v2, Lo/F;

    .line 695
    .line 696
    iget v1, v1, Lo/F;->b:F

    .line 697
    .line 698
    invoke-direct {v2, v4, v1}, Lo/F;-><init>(FF)V

    .line 699
    .line 700
    .line 701
    iget-object v1, v0, Lv/J;->r:Lr/s;

    .line 702
    .line 703
    invoke-virtual {v1, v13}, Lr/s;->d(I)V

    .line 704
    .line 705
    .line 706
    iget-object v1, v0, Lv/J;->x:Lb1/g;

    .line 707
    .line 708
    invoke-virtual {v1, v2}, Lb1/g;->c(Lo/F;)V

    .line 709
    .line 710
    .line 711
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 712
    .line 713
    iget-object v1, v1, Lv/b0;->o:Lo/F;

    .line 714
    .line 715
    iget-object v2, v0, Lv/J;->x:Lb1/g;

    .line 716
    .line 717
    invoke-virtual {v2}, Lb1/g;->d()Lo/F;

    .line 718
    .line 719
    .line 720
    move-result-object v2

    .line 721
    iget v2, v2, Lo/F;->a:F

    .line 722
    .line 723
    invoke-virtual {v0, v1, v2, v15, v15}, Lv/J;->n(Lo/F;FZZ)V

    .line 724
    .line 725
    .line 726
    :cond_1d
    :goto_d
    return-void
.end method

.method public final l(Lo/O;Z)V
    .locals 38

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 4
    .line 5
    iget-object v3, v1, Lv/J;->X:Lv/I;

    .line 6
    .line 7
    iget-object v9, v1, Lv/J;->B:Lv/Q;

    .line 8
    .line 9
    iget v4, v1, Lv/J;->R:I

    .line 10
    .line 11
    iget-boolean v5, v1, Lv/J;->S:Z

    .line 12
    .line 13
    iget-object v2, v1, Lv/J;->u:Lo/N;

    .line 14
    .line 15
    iget-object v8, v1, Lv/J;->v:Lo/M;

    .line 16
    .line 17
    invoke-virtual/range {p1 .. p1}, Lo/O;->p()Z

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    const/4 v12, 0x4

    .line 22
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    if-eqz v6, :cond_0

    .line 28
    .line 29
    new-instance v18, Lv/H;

    .line 30
    .line 31
    sget-object v19, Lv/b0;->u:LL/C;

    .line 32
    .line 33
    const/16 v25, 0x1

    .line 34
    .line 35
    const/16 v26, 0x0

    .line 36
    .line 37
    const-wide/16 v20, 0x0

    .line 38
    .line 39
    const-wide v22, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    const/16 v24, 0x0

    .line 45
    .line 46
    invoke-direct/range {v18 .. v26}, Lv/H;-><init>(LL/C;JJZZZ)V

    .line 47
    .line 48
    .line 49
    move-object/from16 v2, p1

    .line 50
    .line 51
    move-object/from16 v8, v18

    .line 52
    .line 53
    goto/16 :goto_14

    .line 54
    .line 55
    :cond_0
    iget-object v14, v0, Lv/b0;->b:LL/C;

    .line 56
    .line 57
    iget-object v6, v14, LL/C;->a:Ljava/lang/Object;

    .line 58
    .line 59
    iget-object v7, v0, Lv/b0;->a:Lo/O;

    .line 60
    .line 61
    invoke-virtual {v7}, Lo/O;->p()Z

    .line 62
    .line 63
    .line 64
    move-result v19

    .line 65
    if-nez v19, :cond_2

    .line 66
    .line 67
    iget-object v13, v14, LL/C;->a:Ljava/lang/Object;

    .line 68
    .line 69
    invoke-virtual {v7, v13, v8}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    iget-boolean v7, v7, Lo/M;->f:Z

    .line 74
    .line 75
    if-eqz v7, :cond_1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    const/4 v13, 0x0

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    :goto_0
    const/4 v13, 0x1

    .line 81
    :goto_1
    iget-object v7, v0, Lv/b0;->b:LL/C;

    .line 82
    .line 83
    invoke-virtual {v7}, LL/C;->b()Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-nez v7, :cond_4

    .line 88
    .line 89
    if-eqz v13, :cond_3

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_3
    iget-wide v10, v0, Lv/b0;->s:J

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_4
    :goto_2
    iget-wide v10, v0, Lv/b0;->c:J

    .line 96
    .line 97
    :goto_3
    if-eqz v3, :cond_8

    .line 98
    .line 99
    move-object v7, v6

    .line 100
    move v6, v5

    .line 101
    move v5, v4

    .line 102
    const/4 v4, 0x1

    .line 103
    move-object v15, v7

    .line 104
    move-object v7, v2

    .line 105
    move-object/from16 v2, p1

    .line 106
    .line 107
    invoke-static/range {v2 .. v8}, Lv/J;->J(Lo/O;Lv/I;ZIZLo/N;Lo/M;)Landroid/util/Pair;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    if-nez v4, :cond_5

    .line 112
    .line 113
    invoke-virtual {v2, v6}, Lo/O;->a(Z)I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    move/from16 v23, v3

    .line 118
    .line 119
    move-wide v3, v10

    .line 120
    move-object v6, v15

    .line 121
    const/4 v5, 0x0

    .line 122
    const/4 v15, 0x1

    .line 123
    const/16 v18, 0x0

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_5
    iget-wide v5, v3, Lv/I;->c:J

    .line 127
    .line 128
    cmp-long v3, v5, v16

    .line 129
    .line 130
    if-nez v3, :cond_6

    .line 131
    .line 132
    iget-object v3, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 133
    .line 134
    invoke-virtual {v2, v3, v8}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    iget v3, v3, Lo/M;->c:I

    .line 139
    .line 140
    move-wide/from16 v23, v10

    .line 141
    .line 142
    move-object v6, v15

    .line 143
    const/4 v5, 0x0

    .line 144
    move v15, v3

    .line 145
    goto :goto_4

    .line 146
    :cond_6
    iget-object v6, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 147
    .line 148
    iget-object v3, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v3, Ljava/lang/Long;

    .line 151
    .line 152
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 153
    .line 154
    .line 155
    move-result-wide v3

    .line 156
    move-wide/from16 v23, v3

    .line 157
    .line 158
    const/4 v5, 0x1

    .line 159
    const/4 v15, -0x1

    .line 160
    :goto_4
    iget v3, v0, Lv/b0;->e:I

    .line 161
    .line 162
    if-ne v3, v12, :cond_7

    .line 163
    .line 164
    const/4 v3, 0x1

    .line 165
    goto :goto_5

    .line 166
    :cond_7
    const/4 v3, 0x0

    .line 167
    :goto_5
    move/from16 v18, v5

    .line 168
    .line 169
    move v5, v3

    .line 170
    move-wide/from16 v3, v23

    .line 171
    .line 172
    move/from16 v23, v15

    .line 173
    .line 174
    const/4 v15, 0x0

    .line 175
    :goto_6
    move/from16 v33, v5

    .line 176
    .line 177
    move/from16 v34, v15

    .line 178
    .line 179
    move/from16 v35, v18

    .line 180
    .line 181
    move/from16 v2, v23

    .line 182
    .line 183
    move-wide v4, v3

    .line 184
    move-object v3, v7

    .line 185
    move/from16 v18, v13

    .line 186
    .line 187
    const/4 v7, -0x1

    .line 188
    const-wide/16 v12, 0x0

    .line 189
    .line 190
    goto/16 :goto_c

    .line 191
    .line 192
    :cond_8
    move-object v7, v2

    .line 193
    move-object v15, v6

    .line 194
    move-object/from16 v2, p1

    .line 195
    .line 196
    move v6, v5

    .line 197
    move v5, v4

    .line 198
    iget-object v3, v0, Lv/b0;->a:Lo/O;

    .line 199
    .line 200
    invoke-virtual {v3}, Lo/O;->p()Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-eqz v3, :cond_9

    .line 205
    .line 206
    invoke-virtual {v2, v6}, Lo/O;->a(Z)I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    move v2, v3

    .line 211
    move-object v3, v7

    .line 212
    move-wide v4, v10

    .line 213
    move/from16 v18, v13

    .line 214
    .line 215
    move-object v6, v15

    .line 216
    :goto_7
    const/4 v7, -0x1

    .line 217
    const-wide/16 v12, 0x0

    .line 218
    .line 219
    :goto_8
    const/16 v33, 0x0

    .line 220
    .line 221
    const/16 v34, 0x0

    .line 222
    .line 223
    :goto_9
    const/16 v35, 0x0

    .line 224
    .line 225
    goto/16 :goto_c

    .line 226
    .line 227
    :cond_9
    invoke-virtual {v2, v15}, Lo/O;->b(Ljava/lang/Object;)I

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    const/4 v4, -0x1

    .line 232
    if-ne v3, v4, :cond_b

    .line 233
    .line 234
    move-object v3, v7

    .line 235
    iget-object v7, v0, Lv/b0;->a:Lo/O;

    .line 236
    .line 237
    move-object/from16 v36, v8

    .line 238
    .line 239
    move-object v8, v2

    .line 240
    move-object v2, v3

    .line 241
    move-object/from16 v3, v36

    .line 242
    .line 243
    move-object/from16 v36, v15

    .line 244
    .line 245
    move v15, v4

    .line 246
    move v4, v5

    .line 247
    move v5, v6

    .line 248
    move-object/from16 v6, v36

    .line 249
    .line 250
    invoke-static/range {v2 .. v8}, Lv/J;->K(Lo/N;Lo/M;IZLjava/lang/Object;Lo/O;Lo/O;)I

    .line 251
    .line 252
    .line 253
    move-result v4

    .line 254
    move-object/from16 v36, v3

    .line 255
    .line 256
    move-object v3, v2

    .line 257
    move-object v2, v8

    .line 258
    move-object/from16 v8, v36

    .line 259
    .line 260
    if-ne v4, v15, :cond_a

    .line 261
    .line 262
    invoke-virtual {v2, v5}, Lo/O;->a(Z)I

    .line 263
    .line 264
    .line 265
    move-result v4

    .line 266
    const/4 v7, 0x1

    .line 267
    goto :goto_a

    .line 268
    :cond_a
    const/4 v7, 0x0

    .line 269
    :goto_a
    move v2, v4

    .line 270
    move/from16 v34, v7

    .line 271
    .line 272
    move-wide v4, v10

    .line 273
    move/from16 v18, v13

    .line 274
    .line 275
    const/4 v7, -0x1

    .line 276
    const-wide/16 v12, 0x0

    .line 277
    .line 278
    const/16 v33, 0x0

    .line 279
    .line 280
    goto :goto_9

    .line 281
    :cond_b
    move-object v3, v7

    .line 282
    move-object v6, v15

    .line 283
    cmp-long v4, v10, v16

    .line 284
    .line 285
    if-nez v4, :cond_c

    .line 286
    .line 287
    invoke-virtual {v2, v6, v8}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    iget v4, v4, Lo/M;->c:I

    .line 292
    .line 293
    move v2, v4

    .line 294
    move-wide v4, v10

    .line 295
    move/from16 v18, v13

    .line 296
    .line 297
    goto :goto_7

    .line 298
    :cond_c
    if-eqz v13, :cond_e

    .line 299
    .line 300
    iget-object v4, v0, Lv/b0;->a:Lo/O;

    .line 301
    .line 302
    iget-object v5, v14, LL/C;->a:Ljava/lang/Object;

    .line 303
    .line 304
    invoke-virtual {v4, v5, v8}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 305
    .line 306
    .line 307
    iget-object v4, v0, Lv/b0;->a:Lo/O;

    .line 308
    .line 309
    iget v5, v8, Lo/M;->c:I

    .line 310
    .line 311
    move/from16 v18, v13

    .line 312
    .line 313
    const-wide/16 v12, 0x0

    .line 314
    .line 315
    invoke-virtual {v4, v5, v3, v12, v13}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    iget v4, v4, Lo/N;->n:I

    .line 320
    .line 321
    iget-object v5, v0, Lv/b0;->a:Lo/O;

    .line 322
    .line 323
    iget-object v7, v14, LL/C;->a:Ljava/lang/Object;

    .line 324
    .line 325
    invoke-virtual {v5, v7}, Lo/O;->b(Ljava/lang/Object;)I

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    if-ne v4, v5, :cond_d

    .line 330
    .line 331
    iget-wide v4, v8, Lo/M;->e:J

    .line 332
    .line 333
    add-long/2addr v4, v10

    .line 334
    invoke-virtual {v2, v6, v8}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 335
    .line 336
    .line 337
    move-result-object v6

    .line 338
    iget v6, v6, Lo/M;->c:I

    .line 339
    .line 340
    move-wide/from16 v36, v4

    .line 341
    .line 342
    move v5, v6

    .line 343
    move-wide/from16 v6, v36

    .line 344
    .line 345
    move-object v4, v8

    .line 346
    invoke-virtual/range {v2 .. v7}, Lo/O;->i(Lo/N;Lo/M;IJ)Landroid/util/Pair;

    .line 347
    .line 348
    .line 349
    move-result-object v5

    .line 350
    iget-object v6, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 351
    .line 352
    iget-object v2, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 353
    .line 354
    check-cast v2, Ljava/lang/Long;

    .line 355
    .line 356
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 357
    .line 358
    .line 359
    move-result-wide v4

    .line 360
    goto :goto_b

    .line 361
    :cond_d
    move-wide v4, v10

    .line 362
    :goto_b
    const/4 v2, -0x1

    .line 363
    const/4 v7, -0x1

    .line 364
    const/16 v33, 0x0

    .line 365
    .line 366
    const/16 v34, 0x0

    .line 367
    .line 368
    const/16 v35, 0x1

    .line 369
    .line 370
    goto :goto_c

    .line 371
    :cond_e
    move/from16 v18, v13

    .line 372
    .line 373
    const-wide/16 v12, 0x0

    .line 374
    .line 375
    move-wide v4, v10

    .line 376
    const/4 v2, -0x1

    .line 377
    const/4 v7, -0x1

    .line 378
    goto/16 :goto_8

    .line 379
    .line 380
    :goto_c
    if-eq v2, v7, :cond_f

    .line 381
    .line 382
    move/from16 v22, v7

    .line 383
    .line 384
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    move v5, v2

    .line 390
    move-object v4, v8

    .line 391
    move/from16 v8, v22

    .line 392
    .line 393
    move-object/from16 v2, p1

    .line 394
    .line 395
    invoke-virtual/range {v2 .. v7}, Lo/O;->i(Lo/N;Lo/M;IJ)Landroid/util/Pair;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    move-object v7, v4

    .line 400
    iget-object v6, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 401
    .line 402
    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 403
    .line 404
    check-cast v3, Ljava/lang/Long;

    .line 405
    .line 406
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 407
    .line 408
    .line 409
    move-result-wide v4

    .line 410
    move-wide/from16 v31, v16

    .line 411
    .line 412
    goto :goto_d

    .line 413
    :cond_f
    move-object v2, v8

    .line 414
    move v8, v7

    .line 415
    move-object v7, v2

    .line 416
    move-object/from16 v2, p1

    .line 417
    .line 418
    move-wide/from16 v31, v4

    .line 419
    .line 420
    :goto_d
    invoke-virtual {v9, v2, v6, v4, v5}, Lv/Q;->n(Lo/O;Ljava/lang/Object;J)LL/C;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    iget v9, v3, LL/C;->e:I

    .line 425
    .line 426
    if-eq v9, v8, :cond_11

    .line 427
    .line 428
    iget v12, v14, LL/C;->e:I

    .line 429
    .line 430
    if-eq v12, v8, :cond_10

    .line 431
    .line 432
    if-lt v9, v12, :cond_10

    .line 433
    .line 434
    goto :goto_e

    .line 435
    :cond_10
    const/4 v8, 0x0

    .line 436
    goto :goto_f

    .line 437
    :cond_11
    :goto_e
    const/4 v8, 0x1

    .line 438
    :goto_f
    iget-object v9, v14, LL/C;->a:Ljava/lang/Object;

    .line 439
    .line 440
    invoke-virtual {v9, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    move-result v9

    .line 444
    if-eqz v9, :cond_12

    .line 445
    .line 446
    invoke-virtual {v14}, LL/C;->b()Z

    .line 447
    .line 448
    .line 449
    move-result v9

    .line 450
    if-nez v9, :cond_12

    .line 451
    .line 452
    invoke-virtual {v3}, LL/C;->b()Z

    .line 453
    .line 454
    .line 455
    move-result v9

    .line 456
    if-nez v9, :cond_12

    .line 457
    .line 458
    if-eqz v8, :cond_12

    .line 459
    .line 460
    const/4 v8, 0x1

    .line 461
    goto :goto_10

    .line 462
    :cond_12
    const/4 v8, 0x0

    .line 463
    :goto_10
    invoke-virtual {v2, v6, v7}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 464
    .line 465
    .line 466
    move-result-object v6

    .line 467
    if-nez v18, :cond_15

    .line 468
    .line 469
    cmp-long v9, v10, v31

    .line 470
    .line 471
    if-nez v9, :cond_15

    .line 472
    .line 473
    iget-object v9, v14, LL/C;->a:Ljava/lang/Object;

    .line 474
    .line 475
    iget v10, v14, LL/C;->b:I

    .line 476
    .line 477
    iget-object v11, v3, LL/C;->a:Ljava/lang/Object;

    .line 478
    .line 479
    invoke-virtual {v9, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v9

    .line 483
    if-nez v9, :cond_13

    .line 484
    .line 485
    goto :goto_11

    .line 486
    :cond_13
    invoke-virtual {v14}, LL/C;->b()Z

    .line 487
    .line 488
    .line 489
    move-result v9

    .line 490
    if-eqz v9, :cond_14

    .line 491
    .line 492
    invoke-virtual {v6, v10}, Lo/M;->g(I)Z

    .line 493
    .line 494
    .line 495
    :cond_14
    invoke-virtual {v3}, LL/C;->b()Z

    .line 496
    .line 497
    .line 498
    move-result v9

    .line 499
    if-eqz v9, :cond_15

    .line 500
    .line 501
    iget v9, v3, LL/C;->b:I

    .line 502
    .line 503
    invoke-virtual {v6, v9}, Lo/M;->g(I)Z

    .line 504
    .line 505
    .line 506
    :cond_15
    :goto_11
    if-nez v8, :cond_16

    .line 507
    .line 508
    goto :goto_12

    .line 509
    :cond_16
    move-object v3, v14

    .line 510
    :goto_12
    invoke-virtual {v3}, LL/C;->b()Z

    .line 511
    .line 512
    .line 513
    move-result v6

    .line 514
    if-eqz v6, :cond_17

    .line 515
    .line 516
    invoke-virtual {v3, v14}, LL/C;->equals(Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    move-result v4

    .line 520
    if-eqz v4, :cond_18

    .line 521
    .line 522
    iget-wide v4, v0, Lv/b0;->s:J

    .line 523
    .line 524
    :cond_17
    move-wide/from16 v29, v4

    .line 525
    .line 526
    goto :goto_13

    .line 527
    :cond_18
    iget-object v0, v3, LL/C;->a:Ljava/lang/Object;

    .line 528
    .line 529
    invoke-virtual {v2, v0, v7}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 530
    .line 531
    .line 532
    iget v0, v3, LL/C;->c:I

    .line 533
    .line 534
    iget v4, v3, LL/C;->b:I

    .line 535
    .line 536
    invoke-virtual {v7, v4}, Lo/M;->e(I)I

    .line 537
    .line 538
    .line 539
    move-result v4

    .line 540
    if-ne v0, v4, :cond_19

    .line 541
    .line 542
    iget-object v0, v7, Lo/M;->g:Lo/b;

    .line 543
    .line 544
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 545
    .line 546
    .line 547
    :cond_19
    const-wide/16 v29, 0x0

    .line 548
    .line 549
    :goto_13
    new-instance v27, Lv/H;

    .line 550
    .line 551
    move-object/from16 v28, v3

    .line 552
    .line 553
    invoke-direct/range {v27 .. v35}, Lv/H;-><init>(LL/C;JJZZZ)V

    .line 554
    .line 555
    .line 556
    move-object/from16 v8, v27

    .line 557
    .line 558
    :goto_14
    iget-object v9, v8, Lv/H;->a:LL/C;

    .line 559
    .line 560
    iget-wide v10, v8, Lv/H;->c:J

    .line 561
    .line 562
    iget-boolean v6, v8, Lv/H;->d:Z

    .line 563
    .line 564
    iget-wide v12, v8, Lv/H;->b:J

    .line 565
    .line 566
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 567
    .line 568
    iget-object v0, v0, Lv/b0;->b:LL/C;

    .line 569
    .line 570
    invoke-virtual {v0, v9}, LL/C;->equals(Ljava/lang/Object;)Z

    .line 571
    .line 572
    .line 573
    move-result v0

    .line 574
    if-eqz v0, :cond_1b

    .line 575
    .line 576
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 577
    .line 578
    iget-wide v3, v0, Lv/b0;->s:J

    .line 579
    .line 580
    cmp-long v0, v12, v3

    .line 581
    .line 582
    if-eqz v0, :cond_1a

    .line 583
    .line 584
    goto :goto_15

    .line 585
    :cond_1a
    const/4 v14, 0x0

    .line 586
    goto :goto_16

    .line 587
    :cond_1b
    :goto_15
    const/4 v14, 0x1

    .line 588
    :goto_16
    const/16 v18, 0x3

    .line 589
    .line 590
    :try_start_0
    iget-boolean v0, v8, Lv/H;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 591
    .line 592
    if-eqz v0, :cond_1d

    .line 593
    .line 594
    :try_start_1
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 595
    .line 596
    iget v0, v0, Lv/b0;->e:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 597
    .line 598
    const/4 v5, 0x1

    .line 599
    if-eq v0, v5, :cond_1c

    .line 600
    .line 601
    const/4 v15, 0x4

    .line 602
    :try_start_2
    invoke-virtual {v1, v15}, Lv/J;->b0(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 603
    .line 604
    .line 605
    :goto_17
    const/4 v7, 0x0

    .line 606
    goto :goto_19

    .line 607
    :catchall_0
    move-exception v0

    .line 608
    move/from16 v24, v5

    .line 609
    .line 610
    move-wide/from16 v25, v10

    .line 611
    .line 612
    const/4 v15, 0x0

    .line 613
    :goto_18
    move-object v11, v2

    .line 614
    move-object v2, v9

    .line 615
    const/4 v9, 0x2

    .line 616
    goto/16 :goto_30

    .line 617
    .line 618
    :cond_1c
    const/4 v15, 0x4

    .line 619
    goto :goto_17

    .line 620
    :goto_19
    :try_start_3
    invoke-virtual {v1, v7, v7, v7, v5}, Lv/J;->F(ZZZZ)V

    .line 621
    .line 622
    .line 623
    goto :goto_1b

    .line 624
    :catchall_1
    move-exception v0

    .line 625
    :goto_1a
    move/from16 v24, v5

    .line 626
    .line 627
    move v15, v7

    .line 628
    move-wide/from16 v25, v10

    .line 629
    .line 630
    goto :goto_18

    .line 631
    :catchall_2
    move-exception v0

    .line 632
    const/4 v5, 0x1

    .line 633
    const/4 v7, 0x0

    .line 634
    const/4 v15, 0x4

    .line 635
    goto :goto_1a

    .line 636
    :cond_1d
    const/4 v5, 0x1

    .line 637
    const/4 v7, 0x0

    .line 638
    const/4 v15, 0x4

    .line 639
    :goto_1b
    iget-object v0, v1, Lv/J;->j:[Lv/f;

    .line 640
    .line 641
    array-length v3, v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 642
    move v4, v7

    .line 643
    :goto_1c
    if-ge v4, v3, :cond_1f

    .line 644
    .line 645
    :try_start_4
    aget-object v5, v0, v4

    .line 646
    .line 647
    iget-object v7, v5, Lv/f;->y:Lo/O;

    .line 648
    .line 649
    sget v25, Lr/w;->a:I

    .line 650
    .line 651
    invoke-static {v7, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 652
    .line 653
    .line 654
    move-result v7

    .line 655
    if-nez v7, :cond_1e

    .line 656
    .line 657
    iput-object v2, v5, Lv/f;->y:Lo/O;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 658
    .line 659
    :cond_1e
    add-int/lit8 v4, v4, 0x1

    .line 660
    .line 661
    const/4 v5, 0x1

    .line 662
    const/4 v7, 0x0

    .line 663
    goto :goto_1c

    .line 664
    :goto_1d
    move-wide/from16 v25, v10

    .line 665
    .line 666
    const/4 v15, 0x0

    .line 667
    const/16 v24, 0x1

    .line 668
    .line 669
    goto :goto_18

    .line 670
    :catchall_3
    move-exception v0

    .line 671
    goto :goto_1d

    .line 672
    :cond_1f
    if-nez v14, :cond_27

    .line 673
    .line 674
    :try_start_5
    iget-object v2, v1, Lv/J;->B:Lv/Q;

    .line 675
    .line 676
    iget-wide v4, v1, Lv/J;->Y:J
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_7

    .line 677
    .line 678
    :try_start_6
    iget-object v0, v1, Lv/J;->j:[Lv/f;

    .line 679
    .line 680
    iget-object v3, v2, Lv/Q;->j:Lv/O;

    .line 681
    .line 682
    if-nez v3, :cond_20

    .line 683
    .line 684
    move-object/from16 v3, p1

    .line 685
    .line 686
    const-wide/16 v6, 0x0

    .line 687
    .line 688
    :goto_1e
    const/4 v15, 0x0

    .line 689
    const/16 v24, 0x1

    .line 690
    .line 691
    goto/16 :goto_22

    .line 692
    .line 693
    :cond_20
    iget-wide v6, v3, Lv/O;->p:J

    .line 694
    .line 695
    iget-boolean v15, v3, Lv/O;->e:Z

    .line 696
    .line 697
    if-nez v15, :cond_21

    .line 698
    .line 699
    move-object/from16 v3, p1

    .line 700
    .line 701
    goto :goto_1e

    .line 702
    :cond_21
    move-wide/from16 v25, v4

    .line 703
    .line 704
    move-wide v4, v6

    .line 705
    const/4 v7, 0x0

    .line 706
    :goto_1f
    array-length v6, v0

    .line 707
    if-ge v7, v6, :cond_25

    .line 708
    .line 709
    aget-object v6, v0, v7

    .line 710
    .line 711
    invoke-static {v6}, Lv/J;->q(Lv/f;)Z

    .line 712
    .line 713
    .line 714
    move-result v6

    .line 715
    if-eqz v6, :cond_24

    .line 716
    .line 717
    aget-object v6, v0, v7

    .line 718
    .line 719
    iget-object v15, v6, Lv/f;->r:LL/c0;

    .line 720
    .line 721
    move-object/from16 v21, v0

    .line 722
    .line 723
    iget-object v0, v3, Lv/O;->c:[LL/c0;

    .line 724
    .line 725
    aget-object v0, v0, v7

    .line 726
    .line 727
    if-eq v15, v0, :cond_22

    .line 728
    .line 729
    :goto_20
    move-object v0, v2

    .line 730
    move-object v15, v3

    .line 731
    goto :goto_21

    .line 732
    :cond_22
    move-object v0, v2

    .line 733
    move-object v15, v3

    .line 734
    iget-wide v2, v6, Lv/f;->v:J

    .line 735
    .line 736
    const-wide/high16 v27, -0x8000000000000000L

    .line 737
    .line 738
    cmp-long v6, v2, v27

    .line 739
    .line 740
    if-nez v6, :cond_23

    .line 741
    .line 742
    move-object/from16 v3, p1

    .line 743
    .line 744
    move-object v2, v0

    .line 745
    move-wide/from16 v4, v25

    .line 746
    .line 747
    move-wide/from16 v6, v27

    .line 748
    .line 749
    goto :goto_1e

    .line 750
    :cond_23
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 751
    .line 752
    .line 753
    move-result-wide v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 754
    goto :goto_21

    .line 755
    :cond_24
    move-object/from16 v21, v0

    .line 756
    .line 757
    goto :goto_20

    .line 758
    :goto_21
    add-int/lit8 v7, v7, 0x1

    .line 759
    .line 760
    move-object v2, v0

    .line 761
    move-object v3, v15

    .line 762
    move-object/from16 v0, v21

    .line 763
    .line 764
    goto :goto_1f

    .line 765
    :cond_25
    move-object/from16 v3, p1

    .line 766
    .line 767
    move-wide v6, v4

    .line 768
    move-wide/from16 v4, v25

    .line 769
    .line 770
    goto :goto_1e

    .line 771
    :goto_22
    :try_start_7
    invoke-virtual/range {v2 .. v7}, Lv/Q;->q(Lo/O;JJ)Z

    .line 772
    .line 773
    .line 774
    move-result v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 775
    move-object v7, v3

    .line 776
    if-nez v0, :cond_26

    .line 777
    .line 778
    :try_start_8
    invoke-virtual {v1, v15}, Lv/J;->M(Z)V

    .line 779
    .line 780
    .line 781
    :cond_26
    move-object v2, v9

    .line 782
    goto/16 :goto_29

    .line 783
    .line 784
    :catchall_4
    move-exception v0

    .line 785
    :goto_23
    move-object v2, v9

    .line 786
    :goto_24
    move-wide/from16 v25, v10

    .line 787
    .line 788
    const/4 v9, 0x2

    .line 789
    move-object v11, v7

    .line 790
    goto/16 :goto_30

    .line 791
    .line 792
    :catchall_5
    move-exception v0

    .line 793
    move-object v7, v3

    .line 794
    goto :goto_23

    .line 795
    :catchall_6
    move-exception v0

    .line 796
    goto :goto_25

    .line 797
    :catchall_7
    move-exception v0

    .line 798
    :goto_25
    move-object/from16 v7, p1

    .line 799
    .line 800
    const/4 v15, 0x0

    .line 801
    const/16 v24, 0x1

    .line 802
    .line 803
    goto :goto_23

    .line 804
    :cond_27
    move-object v7, v2

    .line 805
    const/4 v15, 0x0

    .line 806
    const/16 v24, 0x1

    .line 807
    .line 808
    invoke-virtual {v7}, Lo/O;->p()Z

    .line 809
    .line 810
    .line 811
    move-result v0

    .line 812
    if-nez v0, :cond_26

    .line 813
    .line 814
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    .line 815
    .line 816
    iget-object v0, v0, Lv/Q;->i:Lv/O;

    .line 817
    .line 818
    :goto_26
    if-eqz v0, :cond_29

    .line 819
    .line 820
    iget-object v2, v0, Lv/O;->g:Lv/P;

    .line 821
    .line 822
    iget-object v2, v2, Lv/P;->a:LL/C;

    .line 823
    .line 824
    invoke-virtual {v2, v9}, LL/C;->equals(Ljava/lang/Object;)Z

    .line 825
    .line 826
    .line 827
    move-result v2

    .line 828
    if-eqz v2, :cond_28

    .line 829
    .line 830
    iget-object v2, v1, Lv/J;->B:Lv/Q;

    .line 831
    .line 832
    iget-object v3, v0, Lv/O;->g:Lv/P;

    .line 833
    .line 834
    invoke-virtual {v2, v7, v3}, Lv/Q;->g(Lo/O;Lv/P;)Lv/P;

    .line 835
    .line 836
    .line 837
    move-result-object v2

    .line 838
    iput-object v2, v0, Lv/O;->g:Lv/P;

    .line 839
    .line 840
    invoke-virtual {v0}, Lv/O;->k()V

    .line 841
    .line 842
    .line 843
    :cond_28
    iget-object v0, v0, Lv/O;->m:Lv/O;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 844
    .line 845
    goto :goto_26

    .line 846
    :cond_29
    :try_start_9
    iget-object v0, v1, Lv/J;->B:Lv/Q;

    .line 847
    .line 848
    iget-object v2, v0, Lv/Q;->i:Lv/O;

    .line 849
    .line 850
    iget-object v0, v0, Lv/Q;->j:Lv/O;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_9

    .line 851
    .line 852
    if-eq v2, v0, :cond_2a

    .line 853
    .line 854
    move/from16 v5, v24

    .line 855
    .line 856
    :goto_27
    move-object v2, v9

    .line 857
    move-wide v3, v12

    .line 858
    goto :goto_28

    .line 859
    :cond_2a
    move v5, v15

    .line 860
    goto :goto_27

    .line 861
    :goto_28
    :try_start_a
    invoke-virtual/range {v1 .. v6}, Lv/J;->O(LL/C;JZZ)J

    .line 862
    .line 863
    .line 864
    move-result-wide v12
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    .line 865
    goto :goto_29

    .line 866
    :catchall_8
    move-exception v0

    .line 867
    move-wide v12, v3

    .line 868
    goto :goto_24

    .line 869
    :catchall_9
    move-exception v0

    .line 870
    goto :goto_23

    .line 871
    :goto_29
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 872
    .line 873
    iget-object v4, v0, Lv/b0;->a:Lo/O;

    .line 874
    .line 875
    iget-object v5, v0, Lv/b0;->b:LL/C;

    .line 876
    .line 877
    iget-boolean v0, v8, Lv/H;->f:Z

    .line 878
    .line 879
    if-eqz v0, :cond_2b

    .line 880
    .line 881
    move-wide v6, v12

    .line 882
    goto :goto_2a

    .line 883
    :cond_2b
    move-wide/from16 v6, v16

    .line 884
    .line 885
    :goto_2a
    const/4 v8, 0x0

    .line 886
    move-object v3, v2

    .line 887
    move-object/from16 v2, p1

    .line 888
    .line 889
    invoke-virtual/range {v1 .. v8}, Lv/J;->l0(Lo/O;LL/C;Lo/O;LL/C;JZ)V

    .line 890
    .line 891
    .line 892
    if-nez v14, :cond_2d

    .line 893
    .line 894
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 895
    .line 896
    iget-wide v4, v0, Lv/b0;->c:J

    .line 897
    .line 898
    cmp-long v0, v10, v4

    .line 899
    .line 900
    if-eqz v0, :cond_2c

    .line 901
    .line 902
    goto :goto_2b

    .line 903
    :cond_2c
    move-object v11, v2

    .line 904
    goto :goto_2f

    .line 905
    :cond_2d
    :goto_2b
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 906
    .line 907
    iget-object v4, v0, Lv/b0;->b:LL/C;

    .line 908
    .line 909
    iget-object v4, v4, LL/C;->a:Ljava/lang/Object;

    .line 910
    .line 911
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 912
    .line 913
    if-eqz v14, :cond_2e

    .line 914
    .line 915
    if-eqz p2, :cond_2e

    .line 916
    .line 917
    invoke-virtual {v0}, Lo/O;->p()Z

    .line 918
    .line 919
    .line 920
    move-result v5

    .line 921
    if-nez v5, :cond_2e

    .line 922
    .line 923
    iget-object v5, v1, Lv/J;->v:Lo/M;

    .line 924
    .line 925
    invoke-virtual {v0, v4, v5}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 926
    .line 927
    .line 928
    move-result-object v0

    .line 929
    iget-boolean v0, v0, Lo/M;->f:Z

    .line 930
    .line 931
    if-nez v0, :cond_2e

    .line 932
    .line 933
    move/from16 v9, v24

    .line 934
    .line 935
    goto :goto_2c

    .line 936
    :cond_2e
    move v9, v15

    .line 937
    :goto_2c
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 938
    .line 939
    iget-wide v7, v0, Lv/b0;->d:J

    .line 940
    .line 941
    invoke-virtual {v2, v4}, Lo/O;->b(Ljava/lang/Object;)I

    .line 942
    .line 943
    .line 944
    move-result v0

    .line 945
    const/4 v4, -0x1

    .line 946
    if-ne v0, v4, :cond_2f

    .line 947
    .line 948
    move-wide v5, v10

    .line 949
    const/4 v10, 0x4

    .line 950
    :goto_2d
    move-object v11, v2

    .line 951
    move-object v2, v3

    .line 952
    move-wide v3, v12

    .line 953
    goto :goto_2e

    .line 954
    :cond_2f
    move-wide v5, v10

    .line 955
    move/from16 v10, v18

    .line 956
    .line 957
    goto :goto_2d

    .line 958
    :goto_2e
    invoke-virtual/range {v1 .. v10}, Lv/J;->o(LL/C;JJJZI)Lv/b0;

    .line 959
    .line 960
    .line 961
    move-result-object v0

    .line 962
    iput-object v0, v1, Lv/J;->J:Lv/b0;

    .line 963
    .line 964
    :goto_2f
    invoke-virtual {v1}, Lv/J;->G()V

    .line 965
    .line 966
    .line 967
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 968
    .line 969
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 970
    .line 971
    invoke-virtual {v1, v11, v0}, Lv/J;->I(Lo/O;Lo/O;)V

    .line 972
    .line 973
    .line 974
    iget-object v0, v1, Lv/J;->J:Lv/b0;

    .line 975
    .line 976
    invoke-virtual {v0, v11}, Lv/b0;->h(Lo/O;)Lv/b0;

    .line 977
    .line 978
    .line 979
    move-result-object v0

    .line 980
    iput-object v0, v1, Lv/J;->J:Lv/b0;

    .line 981
    .line 982
    invoke-virtual {v11}, Lo/O;->p()Z

    .line 983
    .line 984
    .line 985
    move-result v0

    .line 986
    if-nez v0, :cond_30

    .line 987
    .line 988
    const/4 v2, 0x0

    .line 989
    iput-object v2, v1, Lv/J;->X:Lv/I;

    .line 990
    .line 991
    :cond_30
    invoke-virtual {v1, v15}, Lv/J;->k(Z)V

    .line 992
    .line 993
    .line 994
    iget-object v0, v1, Lv/J;->r:Lr/s;

    .line 995
    .line 996
    const/4 v9, 0x2

    .line 997
    invoke-virtual {v0, v9}, Lr/s;->e(I)Z

    .line 998
    .line 999
    .line 1000
    return-void

    .line 1001
    :goto_30
    iget-object v3, v1, Lv/J;->J:Lv/b0;

    .line 1002
    .line 1003
    iget-object v4, v3, Lv/b0;->a:Lo/O;

    .line 1004
    .line 1005
    iget-object v5, v3, Lv/b0;->b:LL/C;

    .line 1006
    .line 1007
    iget-boolean v3, v8, Lv/H;->f:Z

    .line 1008
    .line 1009
    if-eqz v3, :cond_31

    .line 1010
    .line 1011
    move-wide v6, v12

    .line 1012
    goto :goto_31

    .line 1013
    :cond_31
    move-wide/from16 v6, v16

    .line 1014
    .line 1015
    :goto_31
    const/4 v8, 0x0

    .line 1016
    move-object v3, v2

    .line 1017
    move-object v2, v11

    .line 1018
    invoke-virtual/range {v1 .. v8}, Lv/J;->l0(Lo/O;LL/C;Lo/O;LL/C;JZ)V

    .line 1019
    .line 1020
    .line 1021
    move-object v2, v3

    .line 1022
    if-nez v14, :cond_33

    .line 1023
    .line 1024
    iget-object v3, v1, Lv/J;->J:Lv/b0;

    .line 1025
    .line 1026
    iget-wide v3, v3, Lv/b0;->c:J

    .line 1027
    .line 1028
    cmp-long v3, v25, v3

    .line 1029
    .line 1030
    if-eqz v3, :cond_32

    .line 1031
    .line 1032
    goto :goto_32

    .line 1033
    :cond_32
    move v12, v9

    .line 1034
    goto :goto_36

    .line 1035
    :cond_33
    :goto_32
    iget-object v3, v1, Lv/J;->J:Lv/b0;

    .line 1036
    .line 1037
    iget-object v4, v3, Lv/b0;->b:LL/C;

    .line 1038
    .line 1039
    iget-object v4, v4, LL/C;->a:Ljava/lang/Object;

    .line 1040
    .line 1041
    iget-object v3, v3, Lv/b0;->a:Lo/O;

    .line 1042
    .line 1043
    if-eqz v14, :cond_34

    .line 1044
    .line 1045
    if-eqz p2, :cond_34

    .line 1046
    .line 1047
    invoke-virtual {v3}, Lo/O;->p()Z

    .line 1048
    .line 1049
    .line 1050
    move-result v5

    .line 1051
    if-nez v5, :cond_34

    .line 1052
    .line 1053
    iget-object v5, v1, Lv/J;->v:Lo/M;

    .line 1054
    .line 1055
    invoke-virtual {v3, v4, v5}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v3

    .line 1059
    iget-boolean v3, v3, Lo/M;->f:Z

    .line 1060
    .line 1061
    if-nez v3, :cond_34

    .line 1062
    .line 1063
    move/from16 v7, v24

    .line 1064
    .line 1065
    goto :goto_33

    .line 1066
    :cond_34
    move v7, v15

    .line 1067
    :goto_33
    iget-object v3, v1, Lv/J;->J:Lv/b0;

    .line 1068
    .line 1069
    iget-wide v5, v3, Lv/b0;->d:J

    .line 1070
    .line 1071
    invoke-virtual {v11, v4}, Lo/O;->b(Ljava/lang/Object;)I

    .line 1072
    .line 1073
    .line 1074
    move-result v3

    .line 1075
    const/4 v4, -0x1

    .line 1076
    if-ne v3, v4, :cond_35

    .line 1077
    .line 1078
    const/4 v10, 0x4

    .line 1079
    :goto_34
    move-wide v3, v12

    .line 1080
    move v12, v9

    .line 1081
    move v9, v7

    .line 1082
    move-wide v7, v5

    .line 1083
    move-wide/from16 v5, v25

    .line 1084
    .line 1085
    goto :goto_35

    .line 1086
    :cond_35
    move/from16 v10, v18

    .line 1087
    .line 1088
    goto :goto_34

    .line 1089
    :goto_35
    invoke-virtual/range {v1 .. v10}, Lv/J;->o(LL/C;JJJZI)Lv/b0;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v2

    .line 1093
    iput-object v2, v1, Lv/J;->J:Lv/b0;

    .line 1094
    .line 1095
    :goto_36
    invoke-virtual {v1}, Lv/J;->G()V

    .line 1096
    .line 1097
    .line 1098
    iget-object v2, v1, Lv/J;->J:Lv/b0;

    .line 1099
    .line 1100
    iget-object v2, v2, Lv/b0;->a:Lo/O;

    .line 1101
    .line 1102
    invoke-virtual {v1, v11, v2}, Lv/J;->I(Lo/O;Lo/O;)V

    .line 1103
    .line 1104
    .line 1105
    iget-object v2, v1, Lv/J;->J:Lv/b0;

    .line 1106
    .line 1107
    invoke-virtual {v2, v11}, Lv/b0;->h(Lo/O;)Lv/b0;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v2

    .line 1111
    iput-object v2, v1, Lv/J;->J:Lv/b0;

    .line 1112
    .line 1113
    invoke-virtual {v11}, Lo/O;->p()Z

    .line 1114
    .line 1115
    .line 1116
    move-result v2

    .line 1117
    if-nez v2, :cond_36

    .line 1118
    .line 1119
    const/4 v2, 0x0

    .line 1120
    iput-object v2, v1, Lv/J;->X:Lv/I;

    .line 1121
    .line 1122
    :cond_36
    invoke-virtual {v1, v15}, Lv/J;->k(Z)V

    .line 1123
    .line 1124
    .line 1125
    iget-object v2, v1, Lv/J;->r:Lr/s;

    .line 1126
    .line 1127
    invoke-virtual {v2, v12}, Lr/s;->e(I)Z

    .line 1128
    .line 1129
    .line 1130
    throw v0
.end method

.method public final l0(Lo/O;LL/C;Lo/O;LL/C;JZ)V
    .locals 8

    .line 1
    invoke-virtual {p0, p1, p2}, Lv/J;->d0(Lo/O;LL/C;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p2, LL/C;->a:Ljava/lang/Object;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p2}, LL/C;->b()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    sget-object p1, Lo/F;->d:Lo/F;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lv/J;->J:Lv/b0;

    .line 19
    .line 20
    iget-object p1, p1, Lv/b0;->o:Lo/F;

    .line 21
    .line 22
    :goto_0
    iget-object p2, p0, Lv/J;->x:Lb1/g;

    .line 23
    .line 24
    invoke-virtual {p2}, Lb1/g;->d()Lo/F;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-virtual {p3, p1}, Lo/F;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    if-nez p3, :cond_7

    .line 33
    .line 34
    iget-object p3, p0, Lv/J;->r:Lr/s;

    .line 35
    .line 36
    const/16 p4, 0x10

    .line 37
    .line 38
    invoke-virtual {p3, p4}, Lr/s;->d(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, p1}, Lb1/g;->c(Lo/F;)V

    .line 42
    .line 43
    .line 44
    iget-object p2, p0, Lv/J;->J:Lv/b0;

    .line 45
    .line 46
    iget-object p2, p2, Lv/b0;->o:Lo/F;

    .line 47
    .line 48
    iget p1, p1, Lo/F;->a:F

    .line 49
    .line 50
    const/4 p3, 0x0

    .line 51
    invoke-virtual {p0, p2, p1, p3, p3}, Lv/J;->n(Lo/F;FZZ)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_1
    iget-object p2, p0, Lv/J;->v:Lo/M;

    .line 56
    .line 57
    invoke-virtual {p1, v1, p2}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget v0, v0, Lo/M;->c:I

    .line 62
    .line 63
    iget-object v2, p0, Lv/J;->u:Lo/N;

    .line 64
    .line 65
    invoke-virtual {p1, v0, v2}, Lo/O;->n(ILo/N;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, v2, Lo/N;->j:Lo/s;

    .line 69
    .line 70
    iget-object v3, p0, Lv/J;->D:Lv/i;

    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    iget-wide v4, v0, Lo/s;->a:J

    .line 76
    .line 77
    invoke-static {v4, v5}, Lr/w;->J(J)J

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    iput-wide v4, v3, Lv/i;->c:J

    .line 82
    .line 83
    iget-wide v4, v0, Lo/s;->b:J

    .line 84
    .line 85
    invoke-static {v4, v5}, Lr/w;->J(J)J

    .line 86
    .line 87
    .line 88
    move-result-wide v4

    .line 89
    iput-wide v4, v3, Lv/i;->f:J

    .line 90
    .line 91
    iget-wide v4, v0, Lo/s;->c:J

    .line 92
    .line 93
    invoke-static {v4, v5}, Lr/w;->J(J)J

    .line 94
    .line 95
    .line 96
    move-result-wide v4

    .line 97
    iput-wide v4, v3, Lv/i;->g:J

    .line 98
    .line 99
    iget v4, v0, Lo/s;->d:F

    .line 100
    .line 101
    const v5, -0x800001

    .line 102
    .line 103
    .line 104
    cmpl-float v6, v4, v5

    .line 105
    .line 106
    if-eqz v6, :cond_2

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    const v4, 0x3f7851ec    # 0.97f

    .line 110
    .line 111
    .line 112
    :goto_1
    iput v4, v3, Lv/i;->j:F

    .line 113
    .line 114
    iget v0, v0, Lo/s;->e:F

    .line 115
    .line 116
    cmpl-float v5, v0, v5

    .line 117
    .line 118
    if-eqz v5, :cond_3

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_3
    const v0, 0x3f83d70a    # 1.03f

    .line 122
    .line 123
    .line 124
    :goto_2
    iput v0, v3, Lv/i;->i:F

    .line 125
    .line 126
    const/high16 v5, 0x3f800000    # 1.0f

    .line 127
    .line 128
    cmpl-float v4, v4, v5

    .line 129
    .line 130
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    if-nez v4, :cond_4

    .line 136
    .line 137
    cmpl-float v0, v0, v5

    .line 138
    .line 139
    if-nez v0, :cond_4

    .line 140
    .line 141
    iput-wide v6, v3, Lv/i;->c:J

    .line 142
    .line 143
    :cond_4
    invoke-virtual {v3}, Lv/i;->a()V

    .line 144
    .line 145
    .line 146
    cmp-long v0, p5, v6

    .line 147
    .line 148
    if-eqz v0, :cond_5

    .line 149
    .line 150
    invoke-virtual {p0, p1, v1, p5, p6}, Lv/J;->f(Lo/O;Ljava/lang/Object;J)J

    .line 151
    .line 152
    .line 153
    move-result-wide p1

    .line 154
    iput-wide p1, v3, Lv/i;->d:J

    .line 155
    .line 156
    invoke-virtual {v3}, Lv/i;->a()V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :cond_5
    iget-object p1, v2, Lo/N;->a:Ljava/lang/Object;

    .line 161
    .line 162
    invoke-virtual {p3}, Lo/O;->p()Z

    .line 163
    .line 164
    .line 165
    move-result p5

    .line 166
    if-nez p5, :cond_6

    .line 167
    .line 168
    iget-object p4, p4, LL/C;->a:Ljava/lang/Object;

    .line 169
    .line 170
    invoke-virtual {p3, p4, p2}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    iget p2, p2, Lo/M;->c:I

    .line 175
    .line 176
    const-wide/16 p4, 0x0

    .line 177
    .line 178
    invoke-virtual {p3, p2, v2, p4, p5}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    iget-object p2, p2, Lo/N;->a:Ljava/lang/Object;

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_6
    const/4 p2, 0x0

    .line 186
    :goto_3
    invoke-static {p2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    if-eqz p1, :cond_8

    .line 191
    .line 192
    if-eqz p7, :cond_7

    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_7
    return-void

    .line 196
    :cond_8
    :goto_4
    iput-wide v6, v3, Lv/i;->d:J

    .line 197
    .line 198
    invoke-virtual {v3}, Lv/i;->a()V

    .line 199
    .line 200
    .line 201
    return-void
.end method

.method public final m(LL/A;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 2
    .line 3
    iget-object v1, v0, Lv/Q;->k:Lv/O;

    .line 4
    .line 5
    iget-object v2, p0, Lv/J;->x:Lb1/g;

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    iget-object v3, v1, Lv/O;->a:Ljava/lang/Object;

    .line 10
    .line 11
    if-ne v3, p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-boolean p1, v1, Lv/O;->e:Z

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2}, Lb1/g;->d()Lo/F;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget p1, p1, Lo/F;->a:F

    .line 25
    .line 26
    iget-object v2, p0, Lv/J;->J:Lv/b0;

    .line 27
    .line 28
    iget-object v3, v2, Lv/b0;->a:Lo/O;

    .line 29
    .line 30
    iget-boolean v2, v2, Lv/b0;->l:Z

    .line 31
    .line 32
    invoke-virtual {v1, p1, v3, v2}, Lv/O;->f(FLo/O;Z)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object p1, v1, Lv/O;->o:LO/x;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lv/J;->i0(LO/x;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, v0, Lv/Q;->i:Lv/O;

    .line 41
    .line 42
    if-ne v1, p1, :cond_1

    .line 43
    .line 44
    iget-object p1, v1, Lv/O;->g:Lv/P;

    .line 45
    .line 46
    iget-wide v2, p1, Lv/P;->b:J

    .line 47
    .line 48
    invoke-virtual {p0, v2, v3}, Lv/J;->H(J)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lv/J;->j:[Lv/f;

    .line 52
    .line 53
    array-length p1, p1

    .line 54
    new-array p1, p1, [Z

    .line 55
    .line 56
    iget-object v0, v0, Lv/Q;->j:Lv/O;

    .line 57
    .line 58
    invoke-virtual {v0}, Lv/O;->e()J

    .line 59
    .line 60
    .line 61
    move-result-wide v2

    .line 62
    invoke-virtual {p0, p1, v2, v3}, Lv/J;->e([ZJ)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lv/J;->J:Lv/b0;

    .line 66
    .line 67
    iget-object v3, p1, Lv/b0;->b:LL/C;

    .line 68
    .line 69
    iget-object v0, v1, Lv/O;->g:Lv/P;

    .line 70
    .line 71
    iget-wide v4, v0, Lv/P;->b:J

    .line 72
    .line 73
    iget-wide v6, p1, Lv/b0;->c:J

    .line 74
    .line 75
    const/4 v10, 0x0

    .line 76
    const/4 v11, 0x5

    .line 77
    move-wide v8, v4

    .line 78
    move-object v2, p0

    .line 79
    invoke-virtual/range {v2 .. v11}, Lv/J;->o(LL/C;JJJZI)Lv/b0;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    move-object v1, v2

    .line 84
    iput-object p1, v1, Lv/J;->J:Lv/b0;

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    move-object v1, p0

    .line 88
    :goto_0
    invoke-virtual {p0}, Lv/J;->t()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_2
    move-object v1, p0

    .line 93
    const/4 v3, 0x0

    .line 94
    :goto_1
    iget-object v4, v0, Lv/Q;->p:Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    if-ge v3, v4, :cond_4

    .line 101
    .line 102
    iget-object v4, v0, Lv/Q;->p:Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    check-cast v4, Lv/O;

    .line 109
    .line 110
    iget-object v5, v4, Lv/O;->a:Ljava/lang/Object;

    .line 111
    .line 112
    if-ne v5, p1, :cond_3

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_4
    const/4 v4, 0x0

    .line 119
    :goto_2
    if-eqz v4, :cond_5

    .line 120
    .line 121
    iget-boolean v3, v4, Lv/O;->e:Z

    .line 122
    .line 123
    xor-int/lit8 v3, v3, 0x1

    .line 124
    .line 125
    invoke-static {v3}, Lr/k;->g(Z)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2}, Lb1/g;->d()Lo/F;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    iget v2, v2, Lo/F;->a:F

    .line 133
    .line 134
    iget-object v3, v1, Lv/J;->J:Lv/b0;

    .line 135
    .line 136
    iget-object v5, v3, Lv/b0;->a:Lo/O;

    .line 137
    .line 138
    iget-boolean v3, v3, Lv/b0;->l:Z

    .line 139
    .line 140
    invoke-virtual {v4, v2, v5, v3}, Lv/O;->f(FLo/O;Z)V

    .line 141
    .line 142
    .line 143
    iget-object v0, v0, Lv/Q;->l:Lv/O;

    .line 144
    .line 145
    if-eqz v0, :cond_5

    .line 146
    .line 147
    iget-object v0, v0, Lv/O;->a:Ljava/lang/Object;

    .line 148
    .line 149
    if-ne v0, p1, :cond_5

    .line 150
    .line 151
    invoke-virtual {p0}, Lv/J;->u()V

    .line 152
    .line 153
    .line 154
    :cond_5
    return-void
.end method

.method public final m0(ZZ)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lv/J;->O:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lv/J;->z:Lr/q;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    :goto_0
    iput-wide p1, p0, Lv/J;->P:J

    .line 23
    .line 24
    return-void
.end method

.method public final n(Lo/F;FZZ)V
    .locals 4

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    iget-object p3, p0, Lv/J;->K:Lv/G;

    .line 6
    .line 7
    const/4 p4, 0x1

    .line 8
    invoke-virtual {p3, p4}, Lv/G;->c(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p3, p0, Lv/J;->J:Lv/b0;

    .line 12
    .line 13
    invoke-virtual {p3, p1}, Lv/b0;->f(Lo/F;)Lv/b0;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    iput-object p3, p0, Lv/J;->J:Lv/b0;

    .line 18
    .line 19
    :cond_1
    iget p3, p1, Lo/F;->a:F

    .line 20
    .line 21
    iget-object p4, p0, Lv/J;->B:Lv/Q;

    .line 22
    .line 23
    iget-object p4, p4, Lv/Q;->i:Lv/O;

    .line 24
    .line 25
    :goto_0
    const/4 v0, 0x0

    .line 26
    if-eqz p4, :cond_4

    .line 27
    .line 28
    iget-object v1, p4, Lv/O;->o:LO/x;

    .line 29
    .line 30
    iget-object v1, v1, LO/x;->c:[LO/t;

    .line 31
    .line 32
    array-length v2, v1

    .line 33
    :goto_1
    if-ge v0, v2, :cond_3

    .line 34
    .line 35
    aget-object v3, v1, v0

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-interface {v3, p3}, LO/t;->p(F)V

    .line 40
    .line 41
    .line 42
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    iget-object p4, p4, Lv/O;->m:Lv/O;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    iget-object p3, p0, Lv/J;->j:[Lv/f;

    .line 49
    .line 50
    array-length p4, p3

    .line 51
    :goto_2
    if-ge v0, p4, :cond_6

    .line 52
    .line 53
    aget-object v1, p3, v0

    .line 54
    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    iget v2, p1, Lo/F;->a:F

    .line 58
    .line 59
    invoke-virtual {v1, p2, v2}, Lv/f;->A(FF)V

    .line 60
    .line 61
    .line 62
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_6
    return-void
.end method

.method public final declared-synchronized n0(LL/o;J)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lv/J;->z:Lr/q;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    add-long/2addr v0, p2

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    invoke-virtual {p1}, LL/o;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Ljava/lang/Boolean;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    .line 21
    .line 22
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    const-wide/16 v3, 0x0

    .line 26
    .line 27
    cmp-long v3, p2, v3

    .line 28
    .line 29
    if-lez v3, :cond_0

    .line 30
    .line 31
    :try_start_1
    iget-object v3, p0, Lv/J;->z:Lr/q;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p2, p3}, Ljava/lang/Object;->wait(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_2

    .line 42
    :catch_0
    const/4 p2, 0x1

    .line 43
    move v2, p2

    .line 44
    :goto_1
    :try_start_2
    iget-object p2, p0, Lv/J;->z:Lr/q;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 50
    .line 51
    .line 52
    move-result-wide p2

    .line 53
    sub-long p2, v0, p2

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    if-eqz v2, :cond_1

    .line 57
    .line 58
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 63
    .line 64
    .line 65
    :cond_1
    monitor-exit p0

    .line 66
    return-void

    .line 67
    :goto_2
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 68
    throw p1
.end method

.method public final o(LL/C;JJJZI)Lv/b0;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-wide/from16 v5, p4

    .line 6
    .line 7
    move/from16 v1, p9

    .line 8
    .line 9
    iget-boolean v3, v0, Lv/J;->b0:Z

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    if-nez v3, :cond_1

    .line 13
    .line 14
    iget-object v3, v0, Lv/J;->J:Lv/b0;

    .line 15
    .line 16
    iget-wide v8, v3, Lv/b0;->s:J

    .line 17
    .line 18
    cmp-long v3, p2, v8

    .line 19
    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    iget-object v3, v0, Lv/J;->J:Lv/b0;

    .line 23
    .line 24
    iget-object v3, v3, Lv/b0;->b:LL/C;

    .line 25
    .line 26
    invoke-virtual {v2, v3}, LL/C;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v3, v7

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    const/4 v3, 0x1

    .line 36
    :goto_1
    iput-boolean v3, v0, Lv/J;->b0:Z

    .line 37
    .line 38
    invoke-virtual {v0}, Lv/J;->G()V

    .line 39
    .line 40
    .line 41
    iget-object v3, v0, Lv/J;->J:Lv/b0;

    .line 42
    .line 43
    iget-object v8, v3, Lv/b0;->h:LL/k0;

    .line 44
    .line 45
    iget-object v9, v3, Lv/b0;->i:LO/x;

    .line 46
    .line 47
    iget-object v10, v3, Lv/b0;->j:Ljava/util/List;

    .line 48
    .line 49
    iget-object v11, v0, Lv/J;->C:Lv/a0;

    .line 50
    .line 51
    iget-boolean v11, v11, Lv/a0;->k:Z

    .line 52
    .line 53
    if-eqz v11, :cond_f

    .line 54
    .line 55
    iget-object v3, v0, Lv/J;->B:Lv/Q;

    .line 56
    .line 57
    iget-object v3, v3, Lv/Q;->i:Lv/O;

    .line 58
    .line 59
    if-nez v3, :cond_2

    .line 60
    .line 61
    sget-object v8, LL/k0;->d:LL/k0;

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    iget-object v8, v3, Lv/O;->n:LL/k0;

    .line 65
    .line 66
    :goto_2
    if-nez v3, :cond_3

    .line 67
    .line 68
    iget-object v9, v0, Lv/J;->o:LO/x;

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    iget-object v9, v3, Lv/O;->o:LO/x;

    .line 72
    .line 73
    :goto_3
    iget-object v10, v9, LO/x;->c:[LO/t;

    .line 74
    .line 75
    new-instance v11, LS0/F;

    .line 76
    .line 77
    const/4 v12, 0x4

    .line 78
    invoke-direct {v11, v12}, LS0/C;-><init>(I)V

    .line 79
    .line 80
    .line 81
    array-length v12, v10

    .line 82
    move v13, v7

    .line 83
    move v14, v13

    .line 84
    :goto_4
    if-ge v13, v12, :cond_6

    .line 85
    .line 86
    aget-object v15, v10, v13

    .line 87
    .line 88
    if-eqz v15, :cond_5

    .line 89
    .line 90
    invoke-interface {v15, v7}, LO/t;->c(I)Lo/n;

    .line 91
    .line 92
    .line 93
    move-result-object v15

    .line 94
    iget-object v15, v15, Lo/n;->l:Lo/B;

    .line 95
    .line 96
    if-nez v15, :cond_4

    .line 97
    .line 98
    new-instance v15, Lo/B;

    .line 99
    .line 100
    new-array v4, v7, [Lo/A;

    .line 101
    .line 102
    invoke-direct {v15, v4}, Lo/B;-><init>([Lo/A;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v11, v15}, LS0/C;->a(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_4
    invoke-virtual {v11, v15}, LS0/C;->a(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    const/4 v14, 0x1

    .line 113
    :cond_5
    :goto_5
    add-int/lit8 v13, v13, 0x1

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_6
    if-eqz v14, :cond_7

    .line 117
    .line 118
    invoke-virtual {v11}, LS0/F;->f()LS0/Z;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    :goto_6
    move-object v10, v4

    .line 123
    goto :goto_7

    .line 124
    :cond_7
    sget-object v4, LS0/I;->k:LS0/G;

    .line 125
    .line 126
    sget-object v4, LS0/Z;->n:LS0/Z;

    .line 127
    .line 128
    goto :goto_6

    .line 129
    :goto_7
    if-eqz v3, :cond_8

    .line 130
    .line 131
    iget-object v4, v3, Lv/O;->g:Lv/P;

    .line 132
    .line 133
    iget-wide v11, v4, Lv/P;->c:J

    .line 134
    .line 135
    cmp-long v11, v11, v5

    .line 136
    .line 137
    if-eqz v11, :cond_8

    .line 138
    .line 139
    invoke-virtual {v4, v5, v6}, Lv/P;->a(J)Lv/P;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    iput-object v4, v3, Lv/O;->g:Lv/P;

    .line 144
    .line 145
    :cond_8
    iget-object v3, v0, Lv/J;->j:[Lv/f;

    .line 146
    .line 147
    iget-object v4, v0, Lv/J;->B:Lv/Q;

    .line 148
    .line 149
    iget-object v4, v4, Lv/Q;->i:Lv/O;

    .line 150
    .line 151
    if-eqz v4, :cond_e

    .line 152
    .line 153
    iget-object v4, v4, Lv/O;->o:LO/x;

    .line 154
    .line 155
    move v11, v7

    .line 156
    move v12, v11

    .line 157
    :goto_8
    array-length v13, v3

    .line 158
    if-ge v11, v13, :cond_b

    .line 159
    .line 160
    invoke-virtual {v4, v11}, LO/x;->b(I)Z

    .line 161
    .line 162
    .line 163
    move-result v13

    .line 164
    if-eqz v13, :cond_a

    .line 165
    .line 166
    aget-object v13, v3, v11

    .line 167
    .line 168
    iget v13, v13, Lv/f;->k:I

    .line 169
    .line 170
    const/4 v14, 0x1

    .line 171
    if-eq v13, v14, :cond_9

    .line 172
    .line 173
    move v14, v7

    .line 174
    goto :goto_9

    .line 175
    :cond_9
    iget-object v13, v4, LO/x;->b:[Lv/g0;

    .line 176
    .line 177
    aget-object v13, v13, v11

    .line 178
    .line 179
    iget v13, v13, Lv/g0;->a:I

    .line 180
    .line 181
    if-eqz v13, :cond_a

    .line 182
    .line 183
    const/4 v12, 0x1

    .line 184
    :cond_a
    add-int/lit8 v11, v11, 0x1

    .line 185
    .line 186
    goto :goto_8

    .line 187
    :cond_b
    const/4 v14, 0x1

    .line 188
    :goto_9
    if-eqz v12, :cond_c

    .line 189
    .line 190
    if-eqz v14, :cond_c

    .line 191
    .line 192
    const/4 v14, 0x1

    .line 193
    goto :goto_a

    .line 194
    :cond_c
    move v14, v7

    .line 195
    :goto_a
    iget-boolean v3, v0, Lv/J;->V:Z

    .line 196
    .line 197
    if-ne v14, v3, :cond_d

    .line 198
    .line 199
    goto :goto_b

    .line 200
    :cond_d
    iput-boolean v14, v0, Lv/J;->V:Z

    .line 201
    .line 202
    if-nez v14, :cond_e

    .line 203
    .line 204
    iget-object v3, v0, Lv/J;->J:Lv/b0;

    .line 205
    .line 206
    iget-boolean v3, v3, Lv/b0;->p:Z

    .line 207
    .line 208
    if-eqz v3, :cond_e

    .line 209
    .line 210
    iget-object v3, v0, Lv/J;->r:Lr/s;

    .line 211
    .line 212
    const/4 v4, 0x2

    .line 213
    invoke-virtual {v3, v4}, Lr/s;->e(I)Z

    .line 214
    .line 215
    .line 216
    :cond_e
    :goto_b
    move-object v11, v8

    .line 217
    move-object v12, v9

    .line 218
    move-object v13, v10

    .line 219
    goto :goto_c

    .line 220
    :cond_f
    iget-object v3, v3, Lv/b0;->b:LL/C;

    .line 221
    .line 222
    invoke-virtual {v2, v3}, LL/C;->equals(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    if-nez v3, :cond_e

    .line 227
    .line 228
    sget-object v8, LL/k0;->d:LL/k0;

    .line 229
    .line 230
    iget-object v9, v0, Lv/J;->o:LO/x;

    .line 231
    .line 232
    sget-object v10, LS0/Z;->n:LS0/Z;

    .line 233
    .line 234
    goto :goto_b

    .line 235
    :goto_c
    if-eqz p8, :cond_12

    .line 236
    .line 237
    iget-object v3, v0, Lv/J;->K:Lv/G;

    .line 238
    .line 239
    iget-boolean v4, v3, Lv/G;->c:Z

    .line 240
    .line 241
    if-eqz v4, :cond_11

    .line 242
    .line 243
    iget v4, v3, Lv/G;->d:I

    .line 244
    .line 245
    const/4 v8, 0x5

    .line 246
    if-eq v4, v8, :cond_11

    .line 247
    .line 248
    if-ne v1, v8, :cond_10

    .line 249
    .line 250
    const/4 v4, 0x1

    .line 251
    goto :goto_d

    .line 252
    :cond_10
    move v4, v7

    .line 253
    :goto_d
    invoke-static {v4}, Lr/k;->c(Z)V

    .line 254
    .line 255
    .line 256
    goto :goto_e

    .line 257
    :cond_11
    const/4 v14, 0x1

    .line 258
    iput-boolean v14, v3, Lv/G;->b:Z

    .line 259
    .line 260
    iput-boolean v14, v3, Lv/G;->c:Z

    .line 261
    .line 262
    iput v1, v3, Lv/G;->d:I

    .line 263
    .line 264
    :cond_12
    :goto_e
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 265
    .line 266
    iget-wide v3, v1, Lv/b0;->q:J

    .line 267
    .line 268
    invoke-virtual {v0, v3, v4}, Lv/J;->h(J)J

    .line 269
    .line 270
    .line 271
    move-result-wide v9

    .line 272
    move-wide/from16 v3, p2

    .line 273
    .line 274
    move-wide/from16 v7, p6

    .line 275
    .line 276
    invoke-virtual/range {v1 .. v13}, Lv/b0;->c(LL/C;JJJJLL/k0;LO/x;Ljava/util/List;)Lv/b0;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    return-object v1
.end method

.method public final r()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 2
    .line 3
    iget-object v0, v0, Lv/Q;->i:Lv/O;

    .line 4
    .line 5
    iget-object v1, v0, Lv/O;->g:Lv/P;

    .line 6
    .line 7
    iget-wide v1, v1, Lv/P;->e:J

    .line 8
    .line 9
    iget-boolean v0, v0, Lv/O;->e:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    cmp-long v0, v1, v3

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lv/J;->J:Lv/b0;

    .line 23
    .line 24
    iget-wide v3, v0, Lv/b0;->s:J

    .line 25
    .line 26
    cmp-long v0, v3, v1

    .line 27
    .line 28
    if-ltz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Lv/J;->c0()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    :cond_0
    const/4 v0, 0x1

    .line 37
    return v0

    .line 38
    :cond_1
    const/4 v0, 0x0

    .line 39
    return v0
.end method

.method public final s(LL/e0;)V
    .locals 2

    .line 1
    check-cast p1, LL/A;

    .line 2
    .line 3
    iget-object v0, p0, Lv/J;->r:Lr/s;

    .line 4
    .line 5
    const/16 v1, 0x9

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Lr/s;->a(ILjava/lang/Object;)Lr/r;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lr/r;->b()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final t()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lv/J;->B:Lv/Q;

    .line 4
    .line 5
    iget-object v1, v1, Lv/Q;->k:Lv/O;

    .line 6
    .line 7
    invoke-static {v1}, Lv/J;->p(Lv/O;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    const-wide/16 v4, 0x0

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    move v1, v6

    .line 22
    goto/16 :goto_2

    .line 23
    .line 24
    :cond_0
    iget-object v1, v0, Lv/J;->B:Lv/Q;

    .line 25
    .line 26
    iget-object v1, v1, Lv/Q;->k:Lv/O;

    .line 27
    .line 28
    iget-boolean v7, v1, Lv/O;->e:Z

    .line 29
    .line 30
    if-nez v7, :cond_1

    .line 31
    .line 32
    move-wide v7, v4

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v7, v1, Lv/O;->a:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-interface {v7}, LL/e0;->g()J

    .line 37
    .line 38
    .line 39
    move-result-wide v7

    .line 40
    :goto_0
    invoke-virtual {v0, v7, v8}, Lv/J;->h(J)J

    .line 41
    .line 42
    .line 43
    move-result-wide v11

    .line 44
    iget-object v7, v0, Lv/J;->B:Lv/Q;

    .line 45
    .line 46
    iget-object v7, v7, Lv/Q;->i:Lv/O;

    .line 47
    .line 48
    iget-object v7, v0, Lv/J;->J:Lv/b0;

    .line 49
    .line 50
    iget-object v7, v7, Lv/b0;->a:Lo/O;

    .line 51
    .line 52
    iget-object v1, v1, Lv/O;->g:Lv/P;

    .line 53
    .line 54
    iget-object v1, v1, Lv/P;->a:LL/C;

    .line 55
    .line 56
    invoke-virtual {v0, v7, v1}, Lv/J;->d0(Lo/O;LL/C;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    iget-object v1, v0, Lv/J;->D:Lv/i;

    .line 63
    .line 64
    iget-wide v7, v1, Lv/i;->h:J

    .line 65
    .line 66
    move-wide v15, v7

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    move-wide v15, v2

    .line 69
    :goto_1
    new-instance v9, Lv/K;

    .line 70
    .line 71
    iget-object v10, v0, Lv/J;->F:Lw/j;

    .line 72
    .line 73
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 74
    .line 75
    iget-object v1, v1, Lv/b0;->a:Lo/O;

    .line 76
    .line 77
    iget-object v1, v0, Lv/J;->x:Lb1/g;

    .line 78
    .line 79
    invoke-virtual {v1}, Lb1/g;->d()Lo/F;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iget v13, v1, Lo/F;->a:F

    .line 84
    .line 85
    iget-object v1, v0, Lv/J;->J:Lv/b0;

    .line 86
    .line 87
    iget-boolean v1, v1, Lv/b0;->l:Z

    .line 88
    .line 89
    iget-boolean v14, v0, Lv/J;->O:Z

    .line 90
    .line 91
    invoke-direct/range {v9 .. v16}, Lv/K;-><init>(Lw/j;JFZJ)V

    .line 92
    .line 93
    .line 94
    iget-object v1, v0, Lv/J;->p:Lv/k;

    .line 95
    .line 96
    invoke-virtual {v1, v9}, Lv/k;->c(Lv/K;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    iget-object v7, v0, Lv/J;->B:Lv/Q;

    .line 101
    .line 102
    iget-object v7, v7, Lv/Q;->i:Lv/O;

    .line 103
    .line 104
    if-nez v1, :cond_4

    .line 105
    .line 106
    iget-boolean v8, v7, Lv/O;->e:Z

    .line 107
    .line 108
    if-eqz v8, :cond_4

    .line 109
    .line 110
    const-wide/32 v13, 0x7a120

    .line 111
    .line 112
    .line 113
    cmp-long v8, v11, v13

    .line 114
    .line 115
    if-gez v8, :cond_4

    .line 116
    .line 117
    iget-wide v10, v0, Lv/J;->w:J

    .line 118
    .line 119
    cmp-long v8, v10, v4

    .line 120
    .line 121
    if-gtz v8, :cond_3

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_3
    iget-object v1, v7, Lv/O;->a:Ljava/lang/Object;

    .line 125
    .line 126
    iget-object v7, v0, Lv/J;->J:Lv/b0;

    .line 127
    .line 128
    iget-wide v7, v7, Lv/b0;->s:J

    .line 129
    .line 130
    invoke-interface {v1, v7, v8}, LL/A;->u(J)V

    .line 131
    .line 132
    .line 133
    iget-object v1, v0, Lv/J;->p:Lv/k;

    .line 134
    .line 135
    invoke-virtual {v1, v9}, Lv/k;->c(Lv/K;)Z

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    :cond_4
    :goto_2
    iput-boolean v1, v0, Lv/J;->Q:Z

    .line 140
    .line 141
    if-eqz v1, :cond_a

    .line 142
    .line 143
    iget-object v1, v0, Lv/J;->B:Lv/Q;

    .line 144
    .line 145
    iget-object v1, v1, Lv/Q;->k:Lv/O;

    .line 146
    .line 147
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    new-instance v7, Lv/L;

    .line 151
    .line 152
    invoke-direct {v7}, Lv/L;-><init>()V

    .line 153
    .line 154
    .line 155
    iget-wide v8, v0, Lv/J;->Y:J

    .line 156
    .line 157
    iget-wide v10, v1, Lv/O;->p:J

    .line 158
    .line 159
    sub-long/2addr v8, v10

    .line 160
    iput-wide v8, v7, Lv/L;->a:J

    .line 161
    .line 162
    iget-object v8, v0, Lv/J;->x:Lb1/g;

    .line 163
    .line 164
    invoke-virtual {v8}, Lb1/g;->d()Lo/F;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    iget v8, v8, Lo/F;->a:F

    .line 169
    .line 170
    const/4 v9, 0x0

    .line 171
    cmpl-float v9, v8, v9

    .line 172
    .line 173
    const/4 v10, 0x1

    .line 174
    if-gtz v9, :cond_6

    .line 175
    .line 176
    const v9, -0x800001

    .line 177
    .line 178
    .line 179
    cmpl-float v9, v8, v9

    .line 180
    .line 181
    if-nez v9, :cond_5

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_5
    move v9, v6

    .line 185
    goto :goto_4

    .line 186
    :cond_6
    :goto_3
    move v9, v10

    .line 187
    :goto_4
    invoke-static {v9}, Lr/k;->c(Z)V

    .line 188
    .line 189
    .line 190
    iput v8, v7, Lv/L;->b:F

    .line 191
    .line 192
    iget-wide v8, v0, Lv/J;->P:J

    .line 193
    .line 194
    cmp-long v4, v8, v4

    .line 195
    .line 196
    if-gez v4, :cond_8

    .line 197
    .line 198
    cmp-long v2, v8, v2

    .line 199
    .line 200
    if-nez v2, :cond_7

    .line 201
    .line 202
    goto :goto_5

    .line 203
    :cond_7
    move v2, v6

    .line 204
    goto :goto_6

    .line 205
    :cond_8
    :goto_5
    move v2, v10

    .line 206
    :goto_6
    invoke-static {v2}, Lr/k;->c(Z)V

    .line 207
    .line 208
    .line 209
    iput-wide v8, v7, Lv/L;->c:J

    .line 210
    .line 211
    new-instance v2, Lv/M;

    .line 212
    .line 213
    invoke-direct {v2, v7}, Lv/M;-><init>(Lv/L;)V

    .line 214
    .line 215
    .line 216
    iget-object v3, v1, Lv/O;->m:Lv/O;

    .line 217
    .line 218
    if-nez v3, :cond_9

    .line 219
    .line 220
    move v6, v10

    .line 221
    :cond_9
    invoke-static {v6}, Lr/k;->g(Z)V

    .line 222
    .line 223
    .line 224
    iget-object v1, v1, Lv/O;->a:Ljava/lang/Object;

    .line 225
    .line 226
    invoke-interface {v1, v2}, LL/e0;->o(Lv/M;)Z

    .line 227
    .line 228
    .line 229
    :cond_a
    invoke-virtual {v0}, Lv/J;->h0()V

    .line 230
    .line 231
    .line 232
    return-void
.end method

.method public final u()V
    .locals 9

    .line 1
    iget-object v0, p0, Lv/J;->B:Lv/Q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv/Q;->j()V

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, Lv/Q;->l:Lv/O;

    .line 7
    .line 8
    if-eqz v0, :cond_a

    .line 9
    .line 10
    iget-object v1, v0, Lv/O;->a:Ljava/lang/Object;

    .line 11
    .line 12
    iget-boolean v2, v0, Lv/O;->d:Z

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-boolean v2, v0, Lv/O;->e:Z

    .line 17
    .line 18
    if-eqz v2, :cond_a

    .line 19
    .line 20
    :cond_0
    invoke-interface {v1}, LL/e0;->d()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_a

    .line 25
    .line 26
    iget-object v2, p0, Lv/J;->J:Lv/b0;

    .line 27
    .line 28
    iget-object v2, v2, Lv/b0;->a:Lo/O;

    .line 29
    .line 30
    iget-boolean v2, v0, Lv/O;->e:Z

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    invoke-interface {v1}, LL/e0;->p()J

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object v2, p0, Lv/J;->p:Lv/k;

    .line 38
    .line 39
    iget-object v2, v2, Lv/k;->h:Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Lv/j;

    .line 60
    .line 61
    iget-boolean v3, v3, Lv/j;->a:Z

    .line 62
    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    goto/16 :goto_5

    .line 66
    .line 67
    :cond_3
    iget-boolean v2, v0, Lv/O;->d:Z

    .line 68
    .line 69
    const/4 v3, 0x1

    .line 70
    if-nez v2, :cond_4

    .line 71
    .line 72
    iget-object v2, v0, Lv/O;->g:Lv/P;

    .line 73
    .line 74
    iget-wide v4, v2, Lv/P;->b:J

    .line 75
    .line 76
    iput-boolean v3, v0, Lv/O;->d:Z

    .line 77
    .line 78
    invoke-interface {v1, p0, v4, v5}, LL/A;->f(LL/z;J)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_4
    new-instance v2, Lv/L;

    .line 83
    .line 84
    invoke-direct {v2}, Lv/L;-><init>()V

    .line 85
    .line 86
    .line 87
    iget-wide v4, p0, Lv/J;->Y:J

    .line 88
    .line 89
    iget-wide v6, v0, Lv/O;->p:J

    .line 90
    .line 91
    sub-long/2addr v4, v6

    .line 92
    iput-wide v4, v2, Lv/L;->a:J

    .line 93
    .line 94
    iget-object v4, p0, Lv/J;->x:Lb1/g;

    .line 95
    .line 96
    invoke-virtual {v4}, Lb1/g;->d()Lo/F;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    iget v4, v4, Lo/F;->a:F

    .line 101
    .line 102
    const/4 v5, 0x0

    .line 103
    cmpl-float v5, v4, v5

    .line 104
    .line 105
    const/4 v6, 0x0

    .line 106
    if-gtz v5, :cond_6

    .line 107
    .line 108
    const v5, -0x800001

    .line 109
    .line 110
    .line 111
    cmpl-float v5, v4, v5

    .line 112
    .line 113
    if-nez v5, :cond_5

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_5
    move v5, v6

    .line 117
    goto :goto_1

    .line 118
    :cond_6
    :goto_0
    move v5, v3

    .line 119
    :goto_1
    invoke-static {v5}, Lr/k;->c(Z)V

    .line 120
    .line 121
    .line 122
    iput v4, v2, Lv/L;->b:F

    .line 123
    .line 124
    iget-wide v4, p0, Lv/J;->P:J

    .line 125
    .line 126
    const-wide/16 v7, 0x0

    .line 127
    .line 128
    cmp-long v7, v4, v7

    .line 129
    .line 130
    if-gez v7, :cond_8

    .line 131
    .line 132
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    cmp-long v7, v4, v7

    .line 138
    .line 139
    if-nez v7, :cond_7

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_7
    move v7, v6

    .line 143
    goto :goto_3

    .line 144
    :cond_8
    :goto_2
    move v7, v3

    .line 145
    :goto_3
    invoke-static {v7}, Lr/k;->c(Z)V

    .line 146
    .line 147
    .line 148
    iput-wide v4, v2, Lv/L;->c:J

    .line 149
    .line 150
    new-instance v4, Lv/M;

    .line 151
    .line 152
    invoke-direct {v4, v2}, Lv/M;-><init>(Lv/L;)V

    .line 153
    .line 154
    .line 155
    iget-object v0, v0, Lv/O;->m:Lv/O;

    .line 156
    .line 157
    if-nez v0, :cond_9

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_9
    move v3, v6

    .line 161
    :goto_4
    invoke-static {v3}, Lr/k;->g(Z)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v1, v4}, LL/e0;->o(Lv/M;)Z

    .line 165
    .line 166
    .line 167
    :cond_a
    :goto_5
    return-void
.end method

.method public final v()V
    .locals 5

    .line 1
    iget-object v0, p0, Lv/J;->K:Lv/G;

    .line 2
    .line 3
    iget-object v1, p0, Lv/J;->J:Lv/b0;

    .line 4
    .line 5
    iget-boolean v2, v0, Lv/G;->b:Z

    .line 6
    .line 7
    iget-object v3, v0, Lv/G;->e:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v3, Lv/b0;

    .line 10
    .line 11
    if-eq v3, v1, :cond_0

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    :goto_0
    or-int/2addr v2, v3

    .line 17
    iput-boolean v2, v0, Lv/G;->b:Z

    .line 18
    .line 19
    iput-object v1, v0, Lv/G;->e:Ljava/lang/Object;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    iget-object v1, p0, Lv/J;->A:Lv/u;

    .line 24
    .line 25
    iget-object v1, v1, Lv/u;->j:Lv/D;

    .line 26
    .line 27
    iget-object v2, v1, Lv/D;->i:Lr/s;

    .line 28
    .line 29
    new-instance v3, LB/p;

    .line 30
    .line 31
    const/16 v4, 0xa

    .line 32
    .line 33
    invoke-direct {v3, v4, v1, v0}, LB/p;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v3}, Lr/s;->c(Ljava/lang/Runnable;)Z

    .line 37
    .line 38
    .line 39
    new-instance v0, Lv/G;

    .line 40
    .line 41
    iget-object v1, p0, Lv/J;->J:Lv/b0;

    .line 42
    .line 43
    invoke-direct {v0, v1}, Lv/G;-><init>(Lv/b0;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lv/J;->K:Lv/G;

    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public final w(I)V
    .locals 10

    .line 1
    iget-object v0, p0, Lv/J;->j:[Lv/f;

    .line 2
    .line 3
    aget-object v1, v0, p1

    .line 4
    .line 5
    :try_start_0
    iget-object v0, v1, Lv/f;->r:LL/c0;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, LL/c0;->a()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catch_0
    move-exception v0

    .line 15
    goto :goto_0

    .line 16
    :catch_1
    move-exception v0

    .line 17
    :goto_0
    iget v1, v1, Lv/f;->k:I

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    if-eq v1, v2, :cond_1

    .line 21
    .line 22
    const/4 v2, 0x5

    .line 23
    if-ne v1, v2, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    throw v0

    .line 27
    :cond_1
    :goto_1
    iget-object v1, p0, Lv/J;->B:Lv/Q;

    .line 28
    .line 29
    iget-object v1, v1, Lv/Q;->i:Lv/O;

    .line 30
    .line 31
    iget-object v1, v1, Lv/O;->o:LO/x;

    .line 32
    .line 33
    new-instance v2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    const-string v3, "Disabling track due to error: "

    .line 36
    .line 37
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v3, v1, LO/x;->c:[LO/t;

    .line 41
    .line 42
    aget-object v3, v3, p1

    .line 43
    .line 44
    invoke-interface {v3}, LO/t;->m()Lo/n;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {v3}, Lo/n;->c(Lo/n;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    const-string v3, "ExoPlayerImplInternal"

    .line 60
    .line 61
    invoke-static {v3, v2, v0}, Lr/k;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    new-instance v5, LO/x;

    .line 65
    .line 66
    iget-object v0, v1, LO/x;->b:[Lv/g0;

    .line 67
    .line 68
    invoke-virtual {v0}, [Lv/g0;->clone()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, [Lv/g0;

    .line 73
    .line 74
    iget-object v2, v1, LO/x;->c:[LO/t;

    .line 75
    .line 76
    invoke-virtual {v2}, [LO/t;->clone()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, [LO/t;

    .line 81
    .line 82
    iget-object v3, v1, LO/x;->d:Lo/V;

    .line 83
    .line 84
    iget-object v1, v1, LO/x;->e:Ljava/lang/Object;

    .line 85
    .line 86
    invoke-direct {v5, v0, v2, v3, v1}, LO/x;-><init>([Lv/g0;[LO/t;Lo/V;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object v0, v5, LO/x;->b:[Lv/g0;

    .line 90
    .line 91
    const/4 v1, 0x0

    .line 92
    aput-object v1, v0, p1

    .line 93
    .line 94
    iget-object v0, v5, LO/x;->c:[LO/t;

    .line 95
    .line 96
    aput-object v1, v0, p1

    .line 97
    .line 98
    invoke-virtual {p0, p1}, Lv/J;->c(I)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lv/J;->B:Lv/Q;

    .line 102
    .line 103
    iget-object v4, p1, Lv/Q;->i:Lv/O;

    .line 104
    .line 105
    iget-object p1, p0, Lv/J;->J:Lv/b0;

    .line 106
    .line 107
    iget-wide v6, p1, Lv/b0;->s:J

    .line 108
    .line 109
    iget-object p1, v4, Lv/O;->j:[Lv/f;

    .line 110
    .line 111
    array-length p1, p1

    .line 112
    new-array v9, p1, [Z

    .line 113
    .line 114
    const/4 v8, 0x0

    .line 115
    invoke-virtual/range {v4 .. v9}, Lv/O;->a(LO/x;JZ[Z)J

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public final x(IZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lv/J;->m:[Z

    .line 2
    .line 3
    aget-boolean v1, v0, p1

    .line 4
    .line 5
    if-eq v1, p2, :cond_0

    .line 6
    .line 7
    aput-boolean p2, v0, p1

    .line 8
    .line 9
    new-instance v0, Lio/flutter/plugin/platform/e;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1, p2}, Lio/flutter/plugin/platform/e;-><init>(Lv/J;IZ)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lv/J;->H:Lr/s;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lr/s;->c(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final y()V
    .locals 2

    .line 1
    iget-object v0, p0, Lv/J;->C:Lv/a0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv/a0;->b()Lo/O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1}, Lv/J;->l(Lo/O;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final z()V
    .locals 2

    .line 1
    iget-object v0, p0, Lv/J;->K:Lv/G;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lv/G;->c(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    throw v0
.end method
