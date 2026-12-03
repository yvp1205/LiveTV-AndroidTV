.class public final LB/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/A;
.implements LC/s;


# instance fields
.field public A:I

.field public B:LL/k0;

.field public C:[LB/u;

.field public D:[LB/u;

.field public E:I

.field public F:LL/m;

.field public final j:LB/c;

.field public final k:LC/c;

.field public final l:LA/c;

.field public final m:Lt/z;

.field public final n:LA/j;

.field public final o:LA/f;

.field public final p:LB/k;

.field public final q:LA/f;

.field public final r:LP/e;

.field public final s:Ljava/util/IdentityHashMap;

.field public final t:LA/c;

.field public final u:LB/k;

.field public final v:Z

.field public final w:I

.field public final x:Lw/j;

.field public final y:LA/c;

.field public z:LL/z;


# direct methods
.method public constructor <init>(LB/c;LC/c;LA/c;Lt/z;LA/j;LA/f;LB/k;LA/f;LP/e;LB/k;ZILw/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB/m;->j:LB/c;

    .line 5
    .line 6
    iput-object p2, p0, LB/m;->k:LC/c;

    .line 7
    .line 8
    iput-object p3, p0, LB/m;->l:LA/c;

    .line 9
    .line 10
    iput-object p4, p0, LB/m;->m:Lt/z;

    .line 11
    .line 12
    iput-object p5, p0, LB/m;->n:LA/j;

    .line 13
    .line 14
    iput-object p6, p0, LB/m;->o:LA/f;

    .line 15
    .line 16
    iput-object p7, p0, LB/m;->p:LB/k;

    .line 17
    .line 18
    iput-object p8, p0, LB/m;->q:LA/f;

    .line 19
    .line 20
    iput-object p9, p0, LB/m;->r:LP/e;

    .line 21
    .line 22
    iput-object p10, p0, LB/m;->u:LB/k;

    .line 23
    .line 24
    iput-boolean p11, p0, LB/m;->v:Z

    .line 25
    .line 26
    iput p12, p0, LB/m;->w:I

    .line 27
    .line 28
    iput-object p13, p0, LB/m;->x:Lw/j;

    .line 29
    .line 30
    new-instance p1, LA/c;

    .line 31
    .line 32
    const/4 p2, 0x4

    .line 33
    invoke-direct {p1, p0, p2}, LA/c;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LB/m;->y:LA/c;

    .line 37
    .line 38
    invoke-virtual {p10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    new-instance p1, LL/m;

    .line 42
    .line 43
    sget-object p2, LS0/I;->k:LS0/G;

    .line 44
    .line 45
    sget-object p2, LS0/Z;->n:LS0/Z;

    .line 46
    .line 47
    invoke-direct {p1, p2, p2}, LL/m;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, LB/m;->F:LL/m;

    .line 51
    .line 52
    new-instance p1, Ljava/util/IdentityHashMap;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/util/IdentityHashMap;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, LB/m;->s:Ljava/util/IdentityHashMap;

    .line 58
    .line 59
    new-instance p1, LA/c;

    .line 60
    .line 61
    const/4 p2, 0x5

    .line 62
    invoke-direct {p1, p2}, LA/c;-><init>(I)V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, LB/m;->t:LA/c;

    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    new-array p2, p1, [LB/u;

    .line 69
    .line 70
    iput-object p2, p0, LB/m;->C:[LB/u;

    .line 71
    .line 72
    new-array p1, p1, [LB/u;

    .line 73
    .line 74
    iput-object p1, p0, LB/m;->D:[LB/u;

    .line 75
    .line 76
    return-void
.end method

.method public static j(Lo/n;Lo/n;Z)Lo/n;
    .locals 12

    .line 1
    sget-object v0, LS0/I;->k:LS0/G;

    .line 2
    .line 3
    sget-object v0, LS0/Z;->n:LS0/Z;

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p1, Lo/n;->k:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p1, Lo/n;->l:Lo/B;

    .line 11
    .line 12
    iget v3, p1, Lo/n;->C:I

    .line 13
    .line 14
    iget v4, p1, Lo/n;->e:I

    .line 15
    .line 16
    iget v5, p1, Lo/n;->f:I

    .line 17
    .line 18
    iget-object v6, p1, Lo/n;->d:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v7, p1, Lo/n;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object p1, p1, Lo/n;->c:LS0/I;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p1, p0, Lo/n;->k:Ljava/lang/String;

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-static {p1, v2}, Lr/w;->t(Ljava/lang/String;I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v2, p0, Lo/n;->l:Lo/B;

    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    iget v3, p0, Lo/n;->C:I

    .line 37
    .line 38
    iget v4, p0, Lo/n;->e:I

    .line 39
    .line 40
    iget v5, p0, Lo/n;->f:I

    .line 41
    .line 42
    iget-object v6, p0, Lo/n;->d:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v7, p0, Lo/n;->b:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v0, p0, Lo/n;->c:LS0/I;

    .line 47
    .line 48
    move-object v11, v0

    .line 49
    move-object v0, p1

    .line 50
    move-object p1, v11

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 v4, 0x0

    .line 53
    const/4 v6, 0x0

    .line 54
    move-object v3, v0

    .line 55
    move-object v0, p1

    .line 56
    move-object p1, v3

    .line 57
    move v3, v1

    .line 58
    move v5, v4

    .line 59
    move-object v7, v6

    .line 60
    :goto_0
    invoke-static {v0}, Lo/C;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    if-eqz p2, :cond_2

    .line 65
    .line 66
    iget v9, p0, Lo/n;->h:I

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    move v9, v1

    .line 70
    :goto_1
    if-eqz p2, :cond_3

    .line 71
    .line 72
    iget v1, p0, Lo/n;->i:I

    .line 73
    .line 74
    :cond_3
    new-instance p2, Lo/m;

    .line 75
    .line 76
    invoke-direct {p2}, Lo/m;-><init>()V

    .line 77
    .line 78
    .line 79
    iget-object v10, p0, Lo/n;->a:Ljava/lang/String;

    .line 80
    .line 81
    iput-object v10, p2, Lo/m;->a:Ljava/lang/String;

    .line 82
    .line 83
    iput-object v7, p2, Lo/m;->b:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {p1}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p1, p2, Lo/m;->c:LS0/I;

    .line 90
    .line 91
    iget-object p0, p0, Lo/n;->m:Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {p0}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    iput-object p0, p2, Lo/m;->l:Ljava/lang/String;

    .line 98
    .line 99
    invoke-static {v8}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    iput-object p0, p2, Lo/m;->m:Ljava/lang/String;

    .line 104
    .line 105
    iput-object v0, p2, Lo/m;->j:Ljava/lang/String;

    .line 106
    .line 107
    iput-object v2, p2, Lo/m;->k:Lo/B;

    .line 108
    .line 109
    iput v9, p2, Lo/m;->h:I

    .line 110
    .line 111
    iput v1, p2, Lo/m;->i:I

    .line 112
    .line 113
    iput v3, p2, Lo/m;->B:I

    .line 114
    .line 115
    iput v4, p2, Lo/m;->e:I

    .line 116
    .line 117
    iput v5, p2, Lo/m;->f:I

    .line 118
    .line 119
    iput-object v6, p2, Lo/m;->d:Ljava/lang/String;

    .line 120
    .line 121
    new-instance p0, Lo/n;

    .line 122
    .line 123
    invoke-direct {p0, p2}, Lo/n;-><init>(Lo/m;)V

    .line 124
    .line 125
    .line 126
    return-object p0
.end method


# virtual methods
.method public final a()V
    .locals 8

    .line 1
    iget-object v0, p0, LB/m;->C:[LB/u;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_4

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    iget-object v4, v3, LB/u;->s:LP/p;

    .line 10
    .line 11
    iget-object v5, v3, LB/u;->w:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-static {v5}, LS0/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    check-cast v5, LB/l;

    .line 25
    .line 26
    iget-object v6, v3, LB/u;->m:LB/j;

    .line 27
    .line 28
    invoke-virtual {v6, v5}, LB/j;->b(LB/l;)I

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    const/4 v7, 0x1

    .line 33
    if-ne v6, v7, :cond_1

    .line 34
    .line 35
    iput-boolean v7, v5, LB/l;->T:Z

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    if-nez v6, :cond_2

    .line 39
    .line 40
    iget-object v4, v3, LB/u;->A:Landroid/os/Handler;

    .line 41
    .line 42
    new-instance v6, LB/p;

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    invoke-direct {v6, v7, v3, v5}, LB/p;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    const/4 v5, 0x2

    .line 53
    if-ne v6, v5, :cond_3

    .line 54
    .line 55
    iget-boolean v3, v3, LB/u;->c0:Z

    .line 56
    .line 57
    if-nez v3, :cond_3

    .line 58
    .line 59
    invoke-virtual {v4}, LP/p;->d()Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_3

    .line 64
    .line 65
    invoke-virtual {v4}, LP/p;->b()V

    .line 66
    .line 67
    .line 68
    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    iget-object v0, p0, LB/m;->z:LL/z;

    .line 72
    .line 73
    invoke-interface {v0, p0}, LL/d0;->s(LL/e0;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final b(JLv/h0;)J
    .locals 13

    .line 1
    iget-object v0, p0, LB/m;->D:[LB/u;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_4

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    iget v4, v3, LB/u;->J:I

    .line 10
    .line 11
    const/4 v5, 0x2

    .line 12
    if-ne v4, v5, :cond_3

    .line 13
    .line 14
    iget-object v0, v3, LB/u;->m:LB/j;

    .line 15
    .line 16
    iget-object v1, v0, LB/j;->g:LC/c;

    .line 17
    .line 18
    iget-object v2, v0, LB/j;->q:LO/t;

    .line 19
    .line 20
    invoke-interface {v2}, LO/t;->o()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    iget-object v3, v0, LB/j;->e:[Landroid/net/Uri;

    .line 25
    .line 26
    array-length v4, v3

    .line 27
    const/4 v5, 0x1

    .line 28
    if-ge v2, v4, :cond_0

    .line 29
    .line 30
    const/4 v4, -0x1

    .line 31
    if-eq v2, v4, :cond_0

    .line 32
    .line 33
    iget-object v0, v0, LB/j;->q:LO/t;

    .line 34
    .line 35
    invoke-interface {v0}, LO/t;->k()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    aget-object v0, v3, v0

    .line 40
    .line 41
    invoke-virtual {v1, v5, v0}, LC/c;->a(ZLandroid/net/Uri;)LC/j;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    const/4 v0, 0x0

    .line 47
    :goto_1
    if-eqz v0, :cond_4

    .line 48
    .line 49
    iget-object v2, v0, LC/j;->r:LS0/I;

    .line 50
    .line 51
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_4

    .line 56
    .line 57
    iget-boolean v3, v0, LC/n;->c:Z

    .line 58
    .line 59
    if-nez v3, :cond_1

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_1
    iget-wide v3, v0, LC/j;->h:J

    .line 63
    .line 64
    iget-wide v0, v1, LC/c;->w:J

    .line 65
    .line 66
    sub-long/2addr v3, v0

    .line 67
    sub-long v7, p1, v3

    .line 68
    .line 69
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {v2, p1, v5}, Lr/w;->c(Ljava/util/List;Ljava/lang/Long;Z)I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    check-cast p2, LC/g;

    .line 82
    .line 83
    iget-wide v9, p2, LC/h;->n:J

    .line 84
    .line 85
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    sub-int/2addr p2, v5

    .line 90
    if-eq p1, p2, :cond_2

    .line 91
    .line 92
    add-int/2addr p1, v5

    .line 93
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, LC/g;

    .line 98
    .line 99
    iget-wide p1, p1, LC/h;->n:J

    .line 100
    .line 101
    move-wide v11, p1

    .line 102
    :goto_2
    move-object/from16 v6, p3

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_2
    move-wide v11, v9

    .line 106
    goto :goto_2

    .line 107
    :goto_3
    invoke-virtual/range {v6 .. v12}, Lv/h0;->a(JJJ)J

    .line 108
    .line 109
    .line 110
    move-result-wide p1

    .line 111
    add-long/2addr p1, v3

    .line 112
    return-wide p1

    .line 113
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_4
    :goto_4
    return-wide p1
.end method

.method public final c(Landroid/net/Uri;LE/B;Z)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LB/m;->C:[LB/u;

    .line 6
    .line 7
    array-length v3, v2

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x1

    .line 10
    :goto_0
    if-ge v6, v3, :cond_b

    .line 11
    .line 12
    aget-object v8, v2, v6

    .line 13
    .line 14
    iget-object v9, v8, LB/u;->m:LB/j;

    .line 15
    .line 16
    iget-object v10, v9, LB/j;->e:[Landroid/net/Uri;

    .line 17
    .line 18
    invoke-static {v10, v1}, Lr/w;->k([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v11

    .line 22
    if-nez v11, :cond_0

    .line 23
    .line 24
    move-object/from16 v8, p2

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    const/16 v16, 0x1

    .line 28
    .line 29
    goto/16 :goto_7

    .line 30
    .line 31
    :cond_0
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    if-nez p3, :cond_1

    .line 37
    .line 38
    iget-object v8, v8, LB/u;->r:LB/k;

    .line 39
    .line 40
    iget-object v13, v9, LB/j;->q:LO/t;

    .line 41
    .line 42
    invoke-static {v13}, La/a;->m(LO/t;)LP/i;

    .line 43
    .line 44
    .line 45
    move-result-object v13

    .line 46
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    move-object/from16 v8, p2

    .line 50
    .line 51
    invoke-static {v13, v8}, LB/k;->F(LP/i;LE/B;)LA0/g;

    .line 52
    .line 53
    .line 54
    move-result-object v13

    .line 55
    if-eqz v13, :cond_2

    .line 56
    .line 57
    iget v14, v13, LA0/g;->a:I

    .line 58
    .line 59
    const/4 v15, 0x2

    .line 60
    if-ne v14, v15, :cond_2

    .line 61
    .line 62
    iget-wide v13, v13, LA0/g;->b:J

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move-object/from16 v8, p2

    .line 66
    .line 67
    :cond_2
    move-wide v13, v11

    .line 68
    :goto_1
    const/4 v15, 0x0

    .line 69
    const/16 v16, 0x1

    .line 70
    .line 71
    :goto_2
    array-length v4, v10

    .line 72
    const/4 v5, -0x1

    .line 73
    if-ge v15, v4, :cond_4

    .line 74
    .line 75
    aget-object v4, v10, v15

    .line 76
    .line 77
    invoke-virtual {v4, v1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-eqz v4, :cond_3

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_3
    add-int/lit8 v15, v15, 0x1

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    move v15, v5

    .line 88
    :goto_3
    if-ne v15, v5, :cond_6

    .line 89
    .line 90
    :cond_5
    :goto_4
    move/from16 v4, v16

    .line 91
    .line 92
    goto :goto_6

    .line 93
    :cond_6
    iget-object v4, v9, LB/j;->q:LO/t;

    .line 94
    .line 95
    invoke-interface {v4, v15}, LO/t;->u(I)I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-ne v4, v5, :cond_7

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_7
    iget-boolean v5, v9, LB/j;->s:Z

    .line 103
    .line 104
    iget-object v10, v9, LB/j;->o:Landroid/net/Uri;

    .line 105
    .line 106
    invoke-virtual {v1, v10}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v10

    .line 110
    or-int/2addr v5, v10

    .line 111
    iput-boolean v5, v9, LB/j;->s:Z

    .line 112
    .line 113
    cmp-long v5, v13, v11

    .line 114
    .line 115
    if-eqz v5, :cond_5

    .line 116
    .line 117
    iget-object v5, v9, LB/j;->q:LO/t;

    .line 118
    .line 119
    invoke-interface {v5, v13, v14, v4}, LO/t;->i(JI)Z

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    if-eqz v4, :cond_9

    .line 124
    .line 125
    iget-object v4, v9, LB/j;->g:LC/c;

    .line 126
    .line 127
    iget-object v4, v4, LC/c;->m:Ljava/util/HashMap;

    .line 128
    .line 129
    invoke-virtual {v4, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    check-cast v4, LC/b;

    .line 134
    .line 135
    if-eqz v4, :cond_8

    .line 136
    .line 137
    invoke-static {v4, v13, v14}, LC/b;->a(LC/b;J)Z

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    xor-int/lit8 v4, v4, 0x1

    .line 142
    .line 143
    goto :goto_5

    .line 144
    :cond_8
    const/4 v4, 0x0

    .line 145
    :goto_5
    if-eqz v4, :cond_9

    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_9
    const/4 v4, 0x0

    .line 149
    :goto_6
    if-eqz v4, :cond_a

    .line 150
    .line 151
    cmp-long v4, v13, v11

    .line 152
    .line 153
    if-eqz v4, :cond_a

    .line 154
    .line 155
    move/from16 v4, v16

    .line 156
    .line 157
    goto :goto_7

    .line 158
    :cond_a
    const/4 v4, 0x0

    .line 159
    :goto_7
    and-int/2addr v7, v4

    .line 160
    add-int/lit8 v6, v6, 0x1

    .line 161
    .line 162
    goto/16 :goto_0

    .line 163
    .line 164
    :cond_b
    iget-object v1, v0, LB/m;->z:LL/z;

    .line 165
    .line 166
    invoke-interface {v1, v0}, LL/d0;->s(LL/e0;)V

    .line 167
    .line 168
    .line 169
    return v7
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, LB/m;->F:LL/m;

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

.method public final e(Ljava/lang/String;I[Landroid/net/Uri;[Lo/n;Lo/n;Ljava/util/List;Ljava/util/Map;J)LB/u;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, LB/j;

    .line 4
    .line 5
    iget-object v8, v0, LB/m;->t:LA/c;

    .line 6
    .line 7
    iget-object v10, v0, LB/m;->x:Lw/j;

    .line 8
    .line 9
    iget-object v2, v0, LB/m;->j:LB/c;

    .line 10
    .line 11
    iget-object v3, v0, LB/m;->k:LC/c;

    .line 12
    .line 13
    iget-object v6, v0, LB/m;->l:LA/c;

    .line 14
    .line 15
    iget-object v7, v0, LB/m;->m:Lt/z;

    .line 16
    .line 17
    move-object/from16 v4, p3

    .line 18
    .line 19
    move-object/from16 v5, p4

    .line 20
    .line 21
    move-object/from16 v9, p6

    .line 22
    .line 23
    invoke-direct/range {v1 .. v10}, LB/j;-><init>(LB/c;LC/c;[Landroid/net/Uri;[Lo/n;LA/c;Lt/z;LA/c;Ljava/util/List;Lw/j;)V

    .line 24
    .line 25
    .line 26
    new-instance v2, LB/u;

    .line 27
    .line 28
    iget-object v14, v0, LB/m;->q:LA/f;

    .line 29
    .line 30
    iget v15, v0, LB/m;->w:I

    .line 31
    .line 32
    iget-object v4, v0, LB/m;->y:LA/c;

    .line 33
    .line 34
    iget-object v7, v0, LB/m;->r:LP/e;

    .line 35
    .line 36
    iget-object v11, v0, LB/m;->n:LA/j;

    .line 37
    .line 38
    iget-object v12, v0, LB/m;->o:LA/f;

    .line 39
    .line 40
    iget-object v13, v0, LB/m;->p:LB/k;

    .line 41
    .line 42
    move/from16 v3, p2

    .line 43
    .line 44
    move-object/from16 v10, p5

    .line 45
    .line 46
    move-object/from16 v6, p7

    .line 47
    .line 48
    move-wide/from16 v8, p8

    .line 49
    .line 50
    move-object v5, v1

    .line 51
    move-object v1, v2

    .line 52
    move-object/from16 v2, p1

    .line 53
    .line 54
    invoke-direct/range {v1 .. v15}, LB/u;-><init>(Ljava/lang/String;ILA/c;LB/j;Ljava/util/Map;LP/e;JLo/n;LA/j;LA/f;LB/k;LA/f;I)V

    .line 55
    .line 56
    .line 57
    return-object v1
.end method

.method public final f(LL/z;J)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iput-object v1, v0, LB/m;->z:LL/z;

    .line 6
    .line 7
    iget-object v1, v0, LB/m;->k:LC/c;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v2, v1, LC/c;->n:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    iget-object v10, v1, LC/c;->s:LC/m;

    .line 18
    .line 19
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v11, v10, LC/m;->f:Ljava/util/List;

    .line 23
    .line 24
    iget-object v1, v10, LC/m;->e:Ljava/util/List;

    .line 25
    .line 26
    sget-object v7, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    iget-object v12, v10, LC/m;->g:Ljava/util/List;

    .line 33
    .line 34
    const/4 v13, 0x0

    .line 35
    iput v13, v0, LB/m;->A:I

    .line 36
    .line 37
    new-instance v14, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v15, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v3, v0, LB/m;->j:LB/c;

    .line 48
    .line 49
    iget-boolean v4, v0, LB/m;->v:Z

    .line 50
    .line 51
    if-nez v2, :cond_14

    .line 52
    .line 53
    iget-object v2, v10, LC/m;->h:Lo/n;

    .line 54
    .line 55
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    new-array v8, v6, [I

    .line 60
    .line 61
    move/from16 p1, v13

    .line 62
    .line 63
    move/from16 v9, p1

    .line 64
    .line 65
    move/from16 v16, v9

    .line 66
    .line 67
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    move-object/from16 v18, v12

    .line 72
    .line 73
    if-ge v9, v5, :cond_3

    .line 74
    .line 75
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    check-cast v5, LC/l;

    .line 80
    .line 81
    iget-object v5, v5, LC/l;->b:Lo/n;

    .line 82
    .line 83
    iget v12, v5, Lo/n;->v:I

    .line 84
    .line 85
    iget-object v5, v5, Lo/n;->k:Ljava/lang/String;

    .line 86
    .line 87
    if-gtz v12, :cond_0

    .line 88
    .line 89
    const/4 v12, 0x2

    .line 90
    invoke-static {v5, v12}, Lr/w;->t(Ljava/lang/String;I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v20

    .line 94
    if-eqz v20, :cond_1

    .line 95
    .line 96
    :cond_0
    const/16 v19, 0x2

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_1
    const/4 v12, 0x1

    .line 100
    invoke-static {v5, v12}, Lr/w;->t(Ljava/lang/String;I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    if-eqz v5, :cond_2

    .line 105
    .line 106
    aput v12, v8, v9

    .line 107
    .line 108
    add-int/lit8 v13, v13, 0x1

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_2
    const/4 v5, -0x1

    .line 112
    aput v5, v8, v9

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :goto_1
    aput v19, v8, v9

    .line 116
    .line 117
    add-int/lit8 v16, v16, 0x1

    .line 118
    .line 119
    :goto_2
    add-int/lit8 v9, v9, 0x1

    .line 120
    .line 121
    move-object/from16 v12, v18

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_3
    if-lez v16, :cond_4

    .line 125
    .line 126
    move/from16 v6, p1

    .line 127
    .line 128
    move-object v9, v3

    .line 129
    move/from16 v12, v16

    .line 130
    .line 131
    const/4 v5, 0x1

    .line 132
    goto :goto_3

    .line 133
    :cond_4
    if-ge v13, v6, :cond_5

    .line 134
    .line 135
    sub-int/2addr v6, v13

    .line 136
    move/from16 v5, p1

    .line 137
    .line 138
    move-object v9, v3

    .line 139
    move v12, v6

    .line 140
    const/4 v6, 0x1

    .line 141
    goto :goto_3

    .line 142
    :cond_5
    move/from16 v5, p1

    .line 143
    .line 144
    move-object v9, v3

    .line 145
    move v12, v6

    .line 146
    move v6, v5

    .line 147
    :goto_3
    new-array v3, v12, [Landroid/net/Uri;

    .line 148
    .line 149
    move v13, v4

    .line 150
    new-array v4, v12, [Lo/n;

    .line 151
    .line 152
    move/from16 v16, v13

    .line 153
    .line 154
    new-array v13, v12, [I

    .line 155
    .line 156
    move/from16 v0, p1

    .line 157
    .line 158
    move/from16 v20, v0

    .line 159
    .line 160
    move-object/from16 v21, v2

    .line 161
    .line 162
    :goto_4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    if-ge v0, v2, :cond_9

    .line 167
    .line 168
    if-eqz v5, :cond_6

    .line 169
    .line 170
    aget v2, v8, v0

    .line 171
    .line 172
    move-object/from16 v22, v3

    .line 173
    .line 174
    const/4 v3, 0x2

    .line 175
    if-ne v2, v3, :cond_8

    .line 176
    .line 177
    goto :goto_5

    .line 178
    :cond_6
    move-object/from16 v22, v3

    .line 179
    .line 180
    :goto_5
    if-eqz v6, :cond_7

    .line 181
    .line 182
    aget v2, v8, v0

    .line 183
    .line 184
    const/4 v3, 0x1

    .line 185
    if-eq v2, v3, :cond_8

    .line 186
    .line 187
    :cond_7
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    check-cast v2, LC/l;

    .line 192
    .line 193
    iget-object v3, v2, LC/l;->a:Landroid/net/Uri;

    .line 194
    .line 195
    aput-object v3, v22, v20

    .line 196
    .line 197
    iget-object v2, v2, LC/l;->b:Lo/n;

    .line 198
    .line 199
    aput-object v2, v4, v20

    .line 200
    .line 201
    add-int/lit8 v2, v20, 0x1

    .line 202
    .line 203
    aput v0, v13, v20

    .line 204
    .line 205
    move/from16 v20, v2

    .line 206
    .line 207
    :cond_8
    add-int/lit8 v0, v0, 0x1

    .line 208
    .line 209
    move-object/from16 v3, v22

    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_9
    move-object/from16 v22, v3

    .line 213
    .line 214
    aget-object v0, v4, p1

    .line 215
    .line 216
    iget-object v0, v0, Lo/n;->k:Ljava/lang/String;

    .line 217
    .line 218
    const/4 v3, 0x2

    .line 219
    invoke-static {v0, v3}, Lr/w;->s(Ljava/lang/String;I)I

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    const/4 v3, 0x1

    .line 224
    invoke-static {v0, v3}, Lr/w;->s(Ljava/lang/String;I)I

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-eq v0, v3, :cond_a

    .line 229
    .line 230
    if-nez v0, :cond_b

    .line 231
    .line 232
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    if-eqz v2, :cond_b

    .line 237
    .line 238
    :cond_a
    if-gt v1, v3, :cond_b

    .line 239
    .line 240
    add-int v2, v0, v1

    .line 241
    .line 242
    if-lez v2, :cond_b

    .line 243
    .line 244
    move/from16 v17, v3

    .line 245
    .line 246
    goto :goto_6

    .line 247
    :cond_b
    move/from16 v17, p1

    .line 248
    .line 249
    :goto_6
    if-nez v5, :cond_c

    .line 250
    .line 251
    if-lez v0, :cond_c

    .line 252
    .line 253
    move v2, v3

    .line 254
    goto :goto_7

    .line 255
    :cond_c
    move/from16 v2, p1

    .line 256
    .line 257
    :goto_7
    iget-object v5, v10, LC/m;->h:Lo/n;

    .line 258
    .line 259
    iget-object v6, v10, LC/m;->i:Ljava/util/List;

    .line 260
    .line 261
    move v8, v1

    .line 262
    const-string v1, "main"

    .line 263
    .line 264
    move-object/from16 v23, v9

    .line 265
    .line 266
    move-object/from16 v20, v11

    .line 267
    .line 268
    move/from16 v24, v16

    .line 269
    .line 270
    move-object/from16 v11, v21

    .line 271
    .line 272
    move-object/from16 v3, v22

    .line 273
    .line 274
    move/from16 v22, v0

    .line 275
    .line 276
    move/from16 v21, v8

    .line 277
    .line 278
    move-object/from16 v0, p0

    .line 279
    .line 280
    move-wide/from16 v8, p2

    .line 281
    .line 282
    invoke-virtual/range {v0 .. v9}, LB/m;->e(Ljava/lang/String;I[Landroid/net/Uri;[Lo/n;Lo/n;Ljava/util/List;Ljava/util/Map;J)LB/u;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    invoke-virtual {v15, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    if-eqz v24, :cond_13

    .line 293
    .line 294
    if-eqz v17, :cond_13

    .line 295
    .line 296
    new-instance v0, Ljava/util/ArrayList;

    .line 297
    .line 298
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 299
    .line 300
    .line 301
    if-lez v21, :cond_11

    .line 302
    .line 303
    new-array v3, v12, [Lo/n;

    .line 304
    .line 305
    move/from16 v5, p1

    .line 306
    .line 307
    :goto_8
    if-ge v5, v12, :cond_d

    .line 308
    .line 309
    aget-object v6, v4, v5

    .line 310
    .line 311
    iget-object v8, v6, Lo/n;->k:Ljava/lang/String;

    .line 312
    .line 313
    const/4 v9, 0x2

    .line 314
    invoke-static {v8, v9}, Lr/w;->t(Ljava/lang/String;I)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v8

    .line 318
    invoke-static {v8}, Lo/C;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v13

    .line 322
    new-instance v9, Lo/m;

    .line 323
    .line 324
    invoke-direct {v9}, Lo/m;-><init>()V

    .line 325
    .line 326
    .line 327
    move-object/from16 v17, v4

    .line 328
    .line 329
    iget-object v4, v6, Lo/n;->a:Ljava/lang/String;

    .line 330
    .line 331
    iput-object v4, v9, Lo/m;->a:Ljava/lang/String;

    .line 332
    .line 333
    iget-object v4, v6, Lo/n;->b:Ljava/lang/String;

    .line 334
    .line 335
    iput-object v4, v9, Lo/m;->b:Ljava/lang/String;

    .line 336
    .line 337
    iget-object v4, v6, Lo/n;->c:LS0/I;

    .line 338
    .line 339
    invoke-static {v4}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    .line 340
    .line 341
    .line 342
    move-result-object v4

    .line 343
    iput-object v4, v9, Lo/m;->c:LS0/I;

    .line 344
    .line 345
    iget-object v4, v6, Lo/n;->m:Ljava/lang/String;

    .line 346
    .line 347
    invoke-static {v4}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    iput-object v4, v9, Lo/m;->l:Ljava/lang/String;

    .line 352
    .line 353
    invoke-static {v13}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v4

    .line 357
    iput-object v4, v9, Lo/m;->m:Ljava/lang/String;

    .line 358
    .line 359
    iput-object v8, v9, Lo/m;->j:Ljava/lang/String;

    .line 360
    .line 361
    iget-object v4, v6, Lo/n;->l:Lo/B;

    .line 362
    .line 363
    iput-object v4, v9, Lo/m;->k:Lo/B;

    .line 364
    .line 365
    iget v4, v6, Lo/n;->h:I

    .line 366
    .line 367
    iput v4, v9, Lo/m;->h:I

    .line 368
    .line 369
    iget v4, v6, Lo/n;->i:I

    .line 370
    .line 371
    iput v4, v9, Lo/m;->i:I

    .line 372
    .line 373
    iget v4, v6, Lo/n;->u:I

    .line 374
    .line 375
    iput v4, v9, Lo/m;->t:I

    .line 376
    .line 377
    iget v4, v6, Lo/n;->v:I

    .line 378
    .line 379
    iput v4, v9, Lo/m;->u:I

    .line 380
    .line 381
    iget v4, v6, Lo/n;->w:F

    .line 382
    .line 383
    iput v4, v9, Lo/m;->v:F

    .line 384
    .line 385
    iget v4, v6, Lo/n;->e:I

    .line 386
    .line 387
    iput v4, v9, Lo/m;->e:I

    .line 388
    .line 389
    iget v4, v6, Lo/n;->f:I

    .line 390
    .line 391
    iput v4, v9, Lo/m;->f:I

    .line 392
    .line 393
    new-instance v4, Lo/n;

    .line 394
    .line 395
    invoke-direct {v4, v9}, Lo/n;-><init>(Lo/m;)V

    .line 396
    .line 397
    .line 398
    aput-object v4, v3, v5

    .line 399
    .line 400
    add-int/lit8 v5, v5, 0x1

    .line 401
    .line 402
    move-object/from16 v4, v17

    .line 403
    .line 404
    goto :goto_8

    .line 405
    :cond_d
    move-object/from16 v17, v4

    .line 406
    .line 407
    new-instance v4, Lo/P;

    .line 408
    .line 409
    invoke-direct {v4, v1, v3}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    if-lez v22, :cond_f

    .line 416
    .line 417
    if-nez v11, :cond_e

    .line 418
    .line 419
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->isEmpty()Z

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    if-eqz v1, :cond_f

    .line 424
    .line 425
    :cond_e
    new-instance v1, Lo/P;

    .line 426
    .line 427
    aget-object v3, v17, p1

    .line 428
    .line 429
    move/from16 v4, p1

    .line 430
    .line 431
    invoke-static {v3, v11, v4}, LB/m;->j(Lo/n;Lo/n;Z)Lo/n;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    filled-new-array {v3}, [Lo/n;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    const-string v4, "main:audio"

    .line 440
    .line 441
    invoke-direct {v1, v4, v3}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    :cond_f
    iget-object v1, v10, LC/m;->i:Ljava/util/List;

    .line 448
    .line 449
    if-eqz v1, :cond_10

    .line 450
    .line 451
    const/4 v3, 0x0

    .line 452
    :goto_9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 453
    .line 454
    .line 455
    move-result v4

    .line 456
    if-ge v3, v4, :cond_10

    .line 457
    .line 458
    const-string v4, "main:cc:"

    .line 459
    .line 460
    invoke-static {v4, v3}, LB/z;->h(Ljava/lang/String;I)Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v4

    .line 464
    new-instance v5, Lo/P;

    .line 465
    .line 466
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object v6

    .line 470
    check-cast v6, Lo/n;

    .line 471
    .line 472
    move-object/from16 v10, v23

    .line 473
    .line 474
    invoke-virtual {v10, v6}, LB/c;->b(Lo/n;)Lo/n;

    .line 475
    .line 476
    .line 477
    move-result-object v6

    .line 478
    filled-new-array {v6}, [Lo/n;

    .line 479
    .line 480
    .line 481
    move-result-object v6

    .line 482
    invoke-direct {v5, v4, v6}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 486
    .line 487
    .line 488
    add-int/lit8 v3, v3, 0x1

    .line 489
    .line 490
    goto :goto_9

    .line 491
    :cond_10
    move-object/from16 v10, v23

    .line 492
    .line 493
    goto :goto_b

    .line 494
    :cond_11
    move-object/from16 v17, v4

    .line 495
    .line 496
    move-object/from16 v10, v23

    .line 497
    .line 498
    new-array v3, v12, [Lo/n;

    .line 499
    .line 500
    const/4 v4, 0x0

    .line 501
    :goto_a
    if-ge v4, v12, :cond_12

    .line 502
    .line 503
    aget-object v5, v17, v4

    .line 504
    .line 505
    const/4 v6, 0x1

    .line 506
    invoke-static {v5, v11, v6}, LB/m;->j(Lo/n;Lo/n;Z)Lo/n;

    .line 507
    .line 508
    .line 509
    move-result-object v5

    .line 510
    aput-object v5, v3, v4

    .line 511
    .line 512
    add-int/lit8 v4, v4, 0x1

    .line 513
    .line 514
    goto :goto_a

    .line 515
    :cond_12
    new-instance v4, Lo/P;

    .line 516
    .line 517
    invoke-direct {v4, v1, v3}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 521
    .line 522
    .line 523
    :goto_b
    new-instance v1, Lo/P;

    .line 524
    .line 525
    new-instance v3, Lo/m;

    .line 526
    .line 527
    invoke-direct {v3}, Lo/m;-><init>()V

    .line 528
    .line 529
    .line 530
    const-string v4, "ID3"

    .line 531
    .line 532
    iput-object v4, v3, Lo/m;->a:Ljava/lang/String;

    .line 533
    .line 534
    const-string v4, "application/id3"

    .line 535
    .line 536
    invoke-static {v4}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v4

    .line 540
    iput-object v4, v3, Lo/m;->m:Ljava/lang/String;

    .line 541
    .line 542
    new-instance v4, Lo/n;

    .line 543
    .line 544
    invoke-direct {v4, v3}, Lo/n;-><init>(Lo/m;)V

    .line 545
    .line 546
    .line 547
    filled-new-array {v4}, [Lo/n;

    .line 548
    .line 549
    .line 550
    move-result-object v3

    .line 551
    const-string v4, "main:id3"

    .line 552
    .line 553
    invoke-direct {v1, v4, v3}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    .line 554
    .line 555
    .line 556
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 557
    .line 558
    .line 559
    const/4 v4, 0x0

    .line 560
    new-array v3, v4, [Lo/P;

    .line 561
    .line 562
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v3

    .line 566
    check-cast v3, [Lo/P;

    .line 567
    .line 568
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 569
    .line 570
    .line 571
    move-result v0

    .line 572
    filled-new-array {v0}, [I

    .line 573
    .line 574
    .line 575
    move-result-object v0

    .line 576
    invoke-virtual {v2, v3, v0}, LB/u;->F([Lo/P;[I)V

    .line 577
    .line 578
    .line 579
    goto :goto_c

    .line 580
    :cond_13
    move-object/from16 v10, v23

    .line 581
    .line 582
    goto :goto_c

    .line 583
    :cond_14
    move-object v10, v3

    .line 584
    move/from16 v24, v4

    .line 585
    .line 586
    move-object/from16 v20, v11

    .line 587
    .line 588
    move-object/from16 v18, v12

    .line 589
    .line 590
    :goto_c
    new-instance v11, Ljava/util/ArrayList;

    .line 591
    .line 592
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    .line 593
    .line 594
    .line 595
    move-result v0

    .line 596
    invoke-direct {v11, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 597
    .line 598
    .line 599
    new-instance v12, Ljava/util/ArrayList;

    .line 600
    .line 601
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    .line 602
    .line 603
    .line 604
    move-result v0

    .line 605
    invoke-direct {v12, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 606
    .line 607
    .line 608
    new-instance v13, Ljava/util/ArrayList;

    .line 609
    .line 610
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    .line 611
    .line 612
    .line 613
    move-result v0

    .line 614
    invoke-direct {v13, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 615
    .line 616
    .line 617
    new-instance v0, Ljava/util/HashSet;

    .line 618
    .line 619
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 620
    .line 621
    .line 622
    const/4 v1, 0x0

    .line 623
    :goto_d
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    .line 624
    .line 625
    .line 626
    move-result v2

    .line 627
    if-ge v1, v2, :cond_1a

    .line 628
    .line 629
    move-object/from16 v2, v20

    .line 630
    .line 631
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object v3

    .line 635
    check-cast v3, LC/k;

    .line 636
    .line 637
    iget-object v3, v3, LC/k;->c:Ljava/lang/String;

    .line 638
    .line 639
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 640
    .line 641
    .line 642
    move-result v4

    .line 643
    if-nez v4, :cond_15

    .line 644
    .line 645
    move-object/from16 v19, v0

    .line 646
    .line 647
    move/from16 v21, v1

    .line 648
    .line 649
    move-object/from16 v20, v2

    .line 650
    .line 651
    move-object/from16 v0, p0

    .line 652
    .line 653
    goto/16 :goto_10

    .line 654
    .line 655
    :cond_15
    invoke-virtual {v11}, Ljava/util/ArrayList;->clear()V

    .line 656
    .line 657
    .line 658
    invoke-virtual {v12}, Ljava/util/ArrayList;->clear()V

    .line 659
    .line 660
    .line 661
    invoke-virtual {v13}, Ljava/util/ArrayList;->clear()V

    .line 662
    .line 663
    .line 664
    const/4 v4, 0x0

    .line 665
    const/16 v17, 0x1

    .line 666
    .line 667
    :goto_e
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 668
    .line 669
    .line 670
    move-result v5

    .line 671
    if-ge v4, v5, :cond_18

    .line 672
    .line 673
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v5

    .line 677
    check-cast v5, LC/k;

    .line 678
    .line 679
    iget-object v5, v5, LC/k;->c:Ljava/lang/String;

    .line 680
    .line 681
    sget v6, Lr/w;->a:I

    .line 682
    .line 683
    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 684
    .line 685
    .line 686
    move-result v5

    .line 687
    if-eqz v5, :cond_17

    .line 688
    .line 689
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 690
    .line 691
    .line 692
    move-result-object v5

    .line 693
    check-cast v5, LC/k;

    .line 694
    .line 695
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 696
    .line 697
    .line 698
    move-result-object v6

    .line 699
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 700
    .line 701
    .line 702
    iget-object v6, v5, LC/k;->a:Landroid/net/Uri;

    .line 703
    .line 704
    iget-object v5, v5, LC/k;->b:Lo/n;

    .line 705
    .line 706
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 707
    .line 708
    .line 709
    invoke-virtual {v12, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 710
    .line 711
    .line 712
    iget-object v5, v5, Lo/n;->k:Ljava/lang/String;

    .line 713
    .line 714
    const/4 v6, 0x1

    .line 715
    invoke-static {v5, v6}, Lr/w;->s(Ljava/lang/String;I)I

    .line 716
    .line 717
    .line 718
    move-result v5

    .line 719
    if-ne v5, v6, :cond_16

    .line 720
    .line 721
    const/4 v5, 0x1

    .line 722
    goto :goto_f

    .line 723
    :cond_16
    const/4 v5, 0x0

    .line 724
    :goto_f
    and-int v5, v17, v5

    .line 725
    .line 726
    move/from16 v17, v5

    .line 727
    .line 728
    :cond_17
    add-int/lit8 v4, v4, 0x1

    .line 729
    .line 730
    goto :goto_e

    .line 731
    :cond_18
    const-string v4, "audio:"

    .line 732
    .line 733
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    const/4 v4, 0x0

    .line 738
    new-array v5, v4, [Landroid/net/Uri;

    .line 739
    .line 740
    sget v6, Lr/w;->a:I

    .line 741
    .line 742
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v5

    .line 746
    check-cast v5, [Landroid/net/Uri;

    .line 747
    .line 748
    new-array v6, v4, [Lo/n;

    .line 749
    .line 750
    invoke-virtual {v12, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 751
    .line 752
    .line 753
    move-result-object v4

    .line 754
    check-cast v4, [Lo/n;

    .line 755
    .line 756
    move v6, v1

    .line 757
    move-object v1, v3

    .line 758
    move-object v3, v5

    .line 759
    const/4 v5, 0x0

    .line 760
    move v8, v6

    .line 761
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 762
    .line 763
    move-object/from16 v20, v2

    .line 764
    .line 765
    const/4 v2, 0x1

    .line 766
    move-object/from16 v19, v0

    .line 767
    .line 768
    move/from16 v21, v8

    .line 769
    .line 770
    move-object/from16 v0, p0

    .line 771
    .line 772
    move-wide/from16 v8, p2

    .line 773
    .line 774
    invoke-virtual/range {v0 .. v9}, LB/m;->e(Ljava/lang/String;I[Landroid/net/Uri;[Lo/n;Lo/n;Ljava/util/List;Ljava/util/Map;J)LB/u;

    .line 775
    .line 776
    .line 777
    move-result-object v2

    .line 778
    invoke-static {v13}, La/a;->R(Ljava/util/Collection;)[I

    .line 779
    .line 780
    .line 781
    move-result-object v3

    .line 782
    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 783
    .line 784
    .line 785
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 786
    .line 787
    .line 788
    if-eqz v24, :cond_19

    .line 789
    .line 790
    if-eqz v17, :cond_19

    .line 791
    .line 792
    const/4 v4, 0x0

    .line 793
    new-array v3, v4, [Lo/n;

    .line 794
    .line 795
    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 796
    .line 797
    .line 798
    move-result-object v3

    .line 799
    check-cast v3, [Lo/n;

    .line 800
    .line 801
    new-instance v5, Lo/P;

    .line 802
    .line 803
    invoke-direct {v5, v1, v3}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    .line 804
    .line 805
    .line 806
    filled-new-array {v5}, [Lo/P;

    .line 807
    .line 808
    .line 809
    move-result-object v1

    .line 810
    new-array v3, v4, [I

    .line 811
    .line 812
    invoke-virtual {v2, v1, v3}, LB/u;->F([Lo/P;[I)V

    .line 813
    .line 814
    .line 815
    :cond_19
    :goto_10
    add-int/lit8 v1, v21, 0x1

    .line 816
    .line 817
    move-object/from16 v0, v19

    .line 818
    .line 819
    goto/16 :goto_d

    .line 820
    .line 821
    :cond_1a
    move-object/from16 v0, p0

    .line 822
    .line 823
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 824
    .line 825
    .line 826
    move-result v1

    .line 827
    iput v1, v0, LB/m;->E:I

    .line 828
    .line 829
    const/4 v11, 0x0

    .line 830
    :goto_11
    invoke-interface/range {v18 .. v18}, Ljava/util/List;->size()I

    .line 831
    .line 832
    .line 833
    move-result v1

    .line 834
    if-ge v11, v1, :cond_1b

    .line 835
    .line 836
    move-object/from16 v12, v18

    .line 837
    .line 838
    invoke-interface {v12, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 839
    .line 840
    .line 841
    move-result-object v1

    .line 842
    check-cast v1, LC/k;

    .line 843
    .line 844
    new-instance v2, Ljava/lang/StringBuilder;

    .line 845
    .line 846
    const-string v3, "subtitle:"

    .line 847
    .line 848
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 849
    .line 850
    .line 851
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 852
    .line 853
    .line 854
    const-string v3, ":"

    .line 855
    .line 856
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 857
    .line 858
    .line 859
    iget-object v3, v1, LC/k;->c:Ljava/lang/String;

    .line 860
    .line 861
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 862
    .line 863
    .line 864
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 865
    .line 866
    .line 867
    move-result-object v2

    .line 868
    iget-object v13, v1, LC/k;->b:Lo/n;

    .line 869
    .line 870
    iget-object v1, v1, LC/k;->a:Landroid/net/Uri;

    .line 871
    .line 872
    filled-new-array {v1}, [Landroid/net/Uri;

    .line 873
    .line 874
    .line 875
    move-result-object v3

    .line 876
    filled-new-array {v13}, [Lo/n;

    .line 877
    .line 878
    .line 879
    move-result-object v4

    .line 880
    const/4 v5, 0x0

    .line 881
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 882
    .line 883
    move-object v1, v2

    .line 884
    const/4 v2, 0x3

    .line 885
    move-wide/from16 v8, p2

    .line 886
    .line 887
    invoke-virtual/range {v0 .. v9}, LB/m;->e(Ljava/lang/String;I[Landroid/net/Uri;[Lo/n;Lo/n;Ljava/util/List;Ljava/util/Map;J)LB/u;

    .line 888
    .line 889
    .line 890
    move-result-object v2

    .line 891
    filled-new-array {v11}, [I

    .line 892
    .line 893
    .line 894
    move-result-object v3

    .line 895
    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 896
    .line 897
    .line 898
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 899
    .line 900
    .line 901
    new-instance v3, Lo/P;

    .line 902
    .line 903
    invoke-virtual {v10, v13}, LB/c;->b(Lo/n;)Lo/n;

    .line 904
    .line 905
    .line 906
    move-result-object v4

    .line 907
    filled-new-array {v4}, [Lo/n;

    .line 908
    .line 909
    .line 910
    move-result-object v4

    .line 911
    invoke-direct {v3, v1, v4}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    .line 912
    .line 913
    .line 914
    filled-new-array {v3}, [Lo/P;

    .line 915
    .line 916
    .line 917
    move-result-object v1

    .line 918
    const/4 v4, 0x0

    .line 919
    new-array v3, v4, [I

    .line 920
    .line 921
    invoke-virtual {v2, v1, v3}, LB/u;->F([Lo/P;[I)V

    .line 922
    .line 923
    .line 924
    add-int/lit8 v11, v11, 0x1

    .line 925
    .line 926
    goto :goto_11

    .line 927
    :cond_1b
    const/4 v4, 0x0

    .line 928
    new-array v1, v4, [LB/u;

    .line 929
    .line 930
    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 931
    .line 932
    .line 933
    move-result-object v1

    .line 934
    check-cast v1, [LB/u;

    .line 935
    .line 936
    iput-object v1, v0, LB/m;->C:[LB/u;

    .line 937
    .line 938
    new-array v1, v4, [[I

    .line 939
    .line 940
    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 941
    .line 942
    .line 943
    move-result-object v1

    .line 944
    check-cast v1, [[I

    .line 945
    .line 946
    iget-object v1, v0, LB/m;->C:[LB/u;

    .line 947
    .line 948
    array-length v1, v1

    .line 949
    iput v1, v0, LB/m;->A:I

    .line 950
    .line 951
    move v1, v4

    .line 952
    :goto_12
    iget v2, v0, LB/m;->E:I

    .line 953
    .line 954
    if-ge v1, v2, :cond_1c

    .line 955
    .line 956
    iget-object v2, v0, LB/m;->C:[LB/u;

    .line 957
    .line 958
    aget-object v2, v2, v1

    .line 959
    .line 960
    iget-object v2, v2, LB/u;->m:LB/j;

    .line 961
    .line 962
    const/4 v3, 0x1

    .line 963
    iput-boolean v3, v2, LB/j;->l:Z

    .line 964
    .line 965
    add-int/lit8 v1, v1, 0x1

    .line 966
    .line 967
    goto :goto_12

    .line 968
    :cond_1c
    iget-object v1, v0, LB/m;->C:[LB/u;

    .line 969
    .line 970
    array-length v2, v1

    .line 971
    move v13, v4

    .line 972
    :goto_13
    if-ge v13, v2, :cond_1e

    .line 973
    .line 974
    aget-object v3, v1, v13

    .line 975
    .line 976
    iget-boolean v4, v3, LB/u;->M:Z

    .line 977
    .line 978
    if-nez v4, :cond_1d

    .line 979
    .line 980
    new-instance v4, Lv/L;

    .line 981
    .line 982
    invoke-direct {v4}, Lv/L;-><init>()V

    .line 983
    .line 984
    .line 985
    iget-wide v5, v3, LB/u;->Y:J

    .line 986
    .line 987
    iput-wide v5, v4, Lv/L;->a:J

    .line 988
    .line 989
    new-instance v5, Lv/M;

    .line 990
    .line 991
    invoke-direct {v5, v4}, Lv/M;-><init>(Lv/L;)V

    .line 992
    .line 993
    .line 994
    invoke-virtual {v3, v5}, LB/u;->o(Lv/M;)Z

    .line 995
    .line 996
    .line 997
    :cond_1d
    add-int/lit8 v13, v13, 0x1

    .line 998
    .line 999
    goto :goto_13

    .line 1000
    :cond_1e
    iget-object v1, v0, LB/m;->C:[LB/u;

    .line 1001
    .line 1002
    iput-object v1, v0, LB/m;->D:[LB/u;

    .line 1003
    .line 1004
    return-void
.end method

.method public final g()J
    .locals 2

    .line 1
    iget-object v0, p0, LB/m;->F:LL/m;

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
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide v0
.end method

.method public final i([LO/t;[Z[LL/c0;[ZJ)J
    .locals 39

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-wide/from16 v4, p5

    .line 8
    .line 9
    array-length v3, v1

    .line 10
    new-array v12, v3, [I

    .line 11
    .line 12
    array-length v3, v1

    .line 13
    new-array v13, v3, [I

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    array-length v6, v1

    .line 17
    iget-object v15, v0, LB/m;->s:Ljava/util/IdentityHashMap;

    .line 18
    .line 19
    const/4 v7, -0x1

    .line 20
    if-ge v3, v6, :cond_3

    .line 21
    .line 22
    aget-object v6, v2, v3

    .line 23
    .line 24
    if-nez v6, :cond_0

    .line 25
    .line 26
    move v6, v7

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-virtual {v15, v6}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    check-cast v6, Ljava/lang/Integer;

    .line 33
    .line 34
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    :goto_1
    aput v6, v12, v3

    .line 39
    .line 40
    aput v7, v13, v3

    .line 41
    .line 42
    aget-object v6, v1, v3

    .line 43
    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    invoke-interface {v6}, LO/t;->l()Lo/P;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    const/4 v8, 0x0

    .line 51
    :goto_2
    iget-object v9, v0, LB/m;->C:[LB/u;

    .line 52
    .line 53
    array-length v10, v9

    .line 54
    if-ge v8, v10, :cond_2

    .line 55
    .line 56
    aget-object v9, v9, v8

    .line 57
    .line 58
    invoke-virtual {v9}, LB/u;->a()V

    .line 59
    .line 60
    .line 61
    iget-object v9, v9, LB/u;->R:LL/k0;

    .line 62
    .line 63
    invoke-virtual {v9, v6}, LL/k0;->b(Lo/P;)I

    .line 64
    .line 65
    .line 66
    move-result v9

    .line 67
    if-eq v9, v7, :cond_1

    .line 68
    .line 69
    aput v8, v13, v3

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_1
    add-int/lit8 v8, v8, 0x1

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    invoke-virtual {v15}, Ljava/util/IdentityHashMap;->clear()V

    .line 79
    .line 80
    .line 81
    array-length v3, v1

    .line 82
    new-array v6, v3, [LL/c0;

    .line 83
    .line 84
    array-length v8, v1

    .line 85
    new-array v9, v8, [LL/c0;

    .line 86
    .line 87
    array-length v10, v1

    .line 88
    new-array v11, v10, [LO/t;

    .line 89
    .line 90
    const/16 v16, 0x0

    .line 91
    .line 92
    iget-object v14, v0, LB/m;->C:[LB/u;

    .line 93
    .line 94
    array-length v14, v14

    .line 95
    new-array v14, v14, [LB/u;

    .line 96
    .line 97
    move/from16 v17, v8

    .line 98
    .line 99
    move/from16 v8, v16

    .line 100
    .line 101
    move/from16 v18, v8

    .line 102
    .line 103
    move/from16 v19, v18

    .line 104
    .line 105
    :goto_4
    iget-object v7, v0, LB/m;->C:[LB/u;

    .line 106
    .line 107
    array-length v7, v7

    .line 108
    move-object/from16 v21, v9

    .line 109
    .line 110
    if-ge v8, v7, :cond_2a

    .line 111
    .line 112
    move/from16 v7, v16

    .line 113
    .line 114
    const/16 v22, 0x1

    .line 115
    .line 116
    :goto_5
    array-length v9, v1

    .line 117
    move/from16 v23, v3

    .line 118
    .line 119
    if-ge v7, v9, :cond_6

    .line 120
    .line 121
    aget v9, v12, v7

    .line 122
    .line 123
    if-ne v9, v8, :cond_4

    .line 124
    .line 125
    aget-object v9, v2, v7

    .line 126
    .line 127
    goto :goto_6

    .line 128
    :cond_4
    const/4 v9, 0x0

    .line 129
    :goto_6
    aput-object v9, v21, v7

    .line 130
    .line 131
    aget v9, v13, v7

    .line 132
    .line 133
    if-ne v9, v8, :cond_5

    .line 134
    .line 135
    aget-object v3, v1, v7

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_5
    const/4 v3, 0x0

    .line 139
    :goto_7
    aput-object v3, v11, v7

    .line 140
    .line 141
    add-int/lit8 v7, v7, 0x1

    .line 142
    .line 143
    move/from16 v3, v23

    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_6
    iget-object v7, v0, LB/m;->C:[LB/u;

    .line 147
    .line 148
    aget-object v7, v7, v8

    .line 149
    .line 150
    iget-object v9, v7, LB/u;->s:LP/p;

    .line 151
    .line 152
    move/from16 v24, v8

    .line 153
    .line 154
    iget-object v8, v7, LB/u;->m:LB/j;

    .line 155
    .line 156
    const/16 v25, 0x0

    .line 157
    .line 158
    iget-object v3, v8, LB/j;->e:[Landroid/net/Uri;

    .line 159
    .line 160
    move-object/from16 v26, v3

    .line 161
    .line 162
    iget-object v3, v8, LB/j;->g:LC/c;

    .line 163
    .line 164
    move-object/from16 v27, v6

    .line 165
    .line 166
    iget-object v6, v7, LB/u;->w:Ljava/util/ArrayList;

    .line 167
    .line 168
    invoke-virtual {v7}, LB/u;->a()V

    .line 169
    .line 170
    .line 171
    move-object/from16 v28, v6

    .line 172
    .line 173
    iget v6, v7, LB/u;->N:I

    .line 174
    .line 175
    move/from16 v29, v6

    .line 176
    .line 177
    move/from16 v6, v16

    .line 178
    .line 179
    :goto_8
    if-ge v6, v10, :cond_a

    .line 180
    .line 181
    aget-object v30, v21, v6

    .line 182
    .line 183
    move/from16 v31, v6

    .line 184
    .line 185
    move-object/from16 v6, v30

    .line 186
    .line 187
    check-cast v6, LB/o;

    .line 188
    .line 189
    if-eqz v6, :cond_8

    .line 190
    .line 191
    aget-object v30, v11, v31

    .line 192
    .line 193
    if-eqz v30, :cond_7

    .line 194
    .line 195
    aget-boolean v30, p2, v31

    .line 196
    .line 197
    if-nez v30, :cond_8

    .line 198
    .line 199
    :cond_7
    move-object/from16 v30, v9

    .line 200
    .line 201
    goto :goto_9

    .line 202
    :cond_8
    move-object/from16 v30, v9

    .line 203
    .line 204
    move-object/from16 v32, v11

    .line 205
    .line 206
    const/4 v11, -0x1

    .line 207
    goto :goto_a

    .line 208
    :goto_9
    iget v9, v7, LB/u;->N:I

    .line 209
    .line 210
    add-int/lit8 v9, v9, -0x1

    .line 211
    .line 212
    iput v9, v7, LB/u;->N:I

    .line 213
    .line 214
    iget v9, v6, LB/o;->l:I

    .line 215
    .line 216
    move-object/from16 v32, v11

    .line 217
    .line 218
    const/4 v11, -0x1

    .line 219
    if-eq v9, v11, :cond_9

    .line 220
    .line 221
    iget-object v9, v6, LB/o;->k:LB/u;

    .line 222
    .line 223
    iget v11, v6, LB/o;->j:I

    .line 224
    .line 225
    invoke-virtual {v9}, LB/u;->a()V

    .line 226
    .line 227
    .line 228
    move/from16 v33, v11

    .line 229
    .line 230
    iget-object v11, v9, LB/u;->T:[I

    .line 231
    .line 232
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    iget-object v11, v9, LB/u;->T:[I

    .line 236
    .line 237
    aget v11, v11, v33

    .line 238
    .line 239
    move/from16 v33, v11

    .line 240
    .line 241
    iget-object v11, v9, LB/u;->W:[Z

    .line 242
    .line 243
    aget-boolean v11, v11, v33

    .line 244
    .line 245
    invoke-static {v11}, Lr/k;->g(Z)V

    .line 246
    .line 247
    .line 248
    iget-object v9, v9, LB/u;->W:[Z

    .line 249
    .line 250
    aput-boolean v16, v9, v33

    .line 251
    .line 252
    const/4 v11, -0x1

    .line 253
    iput v11, v6, LB/o;->l:I

    .line 254
    .line 255
    :cond_9
    aput-object v25, v21, v31

    .line 256
    .line 257
    :goto_a
    add-int/lit8 v6, v31, 0x1

    .line 258
    .line 259
    move-object/from16 v9, v30

    .line 260
    .line 261
    move-object/from16 v11, v32

    .line 262
    .line 263
    goto :goto_8

    .line 264
    :cond_a
    move-object/from16 v30, v9

    .line 265
    .line 266
    move-object/from16 v32, v11

    .line 267
    .line 268
    const/4 v11, -0x1

    .line 269
    if-nez v19, :cond_b

    .line 270
    .line 271
    iget-boolean v6, v7, LB/u;->b0:Z

    .line 272
    .line 273
    if-eqz v6, :cond_d

    .line 274
    .line 275
    if-nez v29, :cond_c

    .line 276
    .line 277
    :cond_b
    move-object/from16 v20, v12

    .line 278
    .line 279
    goto :goto_c

    .line 280
    :cond_c
    move-object/from16 v20, v12

    .line 281
    .line 282
    goto :goto_b

    .line 283
    :cond_d
    move-object/from16 v20, v12

    .line 284
    .line 285
    iget-wide v11, v7, LB/u;->Y:J

    .line 286
    .line 287
    cmp-long v9, v4, v11

    .line 288
    .line 289
    if-eqz v9, :cond_e

    .line 290
    .line 291
    goto :goto_c

    .line 292
    :cond_e
    :goto_b
    move/from16 v9, v16

    .line 293
    .line 294
    goto :goto_d

    .line 295
    :goto_c
    move/from16 v9, v22

    .line 296
    .line 297
    :goto_d
    iget-object v11, v8, LB/j;->q:LO/t;

    .line 298
    .line 299
    move v12, v9

    .line 300
    move-object v6, v11

    .line 301
    move/from16 v9, v16

    .line 302
    .line 303
    :goto_e
    if-ge v9, v10, :cond_14

    .line 304
    .line 305
    move/from16 v31, v9

    .line 306
    .line 307
    aget-object v9, v32, v31

    .line 308
    .line 309
    if-nez v9, :cond_f

    .line 310
    .line 311
    move/from16 v33, v10

    .line 312
    .line 313
    goto :goto_10

    .line 314
    :cond_f
    move/from16 v33, v10

    .line 315
    .line 316
    iget-object v10, v7, LB/u;->R:LL/k0;

    .line 317
    .line 318
    move/from16 v34, v12

    .line 319
    .line 320
    invoke-interface {v9}, LO/t;->l()Lo/P;

    .line 321
    .line 322
    .line 323
    move-result-object v12

    .line 324
    invoke-virtual {v10, v12}, LL/k0;->b(Lo/P;)I

    .line 325
    .line 326
    .line 327
    move-result v10

    .line 328
    iget v12, v7, LB/u;->U:I

    .line 329
    .line 330
    if-ne v10, v12, :cond_11

    .line 331
    .line 332
    iget-object v6, v8, LB/j;->q:LO/t;

    .line 333
    .line 334
    invoke-interface {v6}, LO/t;->k()I

    .line 335
    .line 336
    .line 337
    move-result v6

    .line 338
    aget-object v6, v26, v6

    .line 339
    .line 340
    iget-object v12, v3, LC/c;->m:Ljava/util/HashMap;

    .line 341
    .line 342
    invoke-virtual {v12, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v6

    .line 346
    check-cast v6, LC/b;

    .line 347
    .line 348
    if-eqz v6, :cond_10

    .line 349
    .line 350
    move/from16 v12, v16

    .line 351
    .line 352
    iput-boolean v12, v6, LC/b;->t:Z

    .line 353
    .line 354
    :cond_10
    iput-object v9, v8, LB/j;->q:LO/t;

    .line 355
    .line 356
    move-object v6, v9

    .line 357
    :cond_11
    aget-object v9, v21, v31

    .line 358
    .line 359
    if-nez v9, :cond_13

    .line 360
    .line 361
    iget v9, v7, LB/u;->N:I

    .line 362
    .line 363
    add-int/lit8 v9, v9, 0x1

    .line 364
    .line 365
    iput v9, v7, LB/u;->N:I

    .line 366
    .line 367
    new-instance v9, LB/o;

    .line 368
    .line 369
    invoke-direct {v9, v7, v10}, LB/o;-><init>(LB/u;I)V

    .line 370
    .line 371
    .line 372
    aput-object v9, v21, v31

    .line 373
    .line 374
    aput-boolean v22, p4, v31

    .line 375
    .line 376
    iget-object v12, v7, LB/u;->T:[I

    .line 377
    .line 378
    if-eqz v12, :cond_13

    .line 379
    .line 380
    invoke-virtual {v9}, LB/o;->b()V

    .line 381
    .line 382
    .line 383
    if-nez v34, :cond_13

    .line 384
    .line 385
    iget-object v9, v7, LB/u;->E:[LB/t;

    .line 386
    .line 387
    iget-object v12, v7, LB/u;->T:[I

    .line 388
    .line 389
    aget v10, v12, v10

    .line 390
    .line 391
    aget-object v9, v9, v10

    .line 392
    .line 393
    invoke-virtual {v9}, LL/b0;->n()I

    .line 394
    .line 395
    .line 396
    move-result v10

    .line 397
    if-eqz v10, :cond_12

    .line 398
    .line 399
    move/from16 v10, v22

    .line 400
    .line 401
    invoke-virtual {v9, v4, v5, v10}, LL/b0;->A(JZ)Z

    .line 402
    .line 403
    .line 404
    move-result v9

    .line 405
    if-nez v9, :cond_12

    .line 406
    .line 407
    const/4 v9, 0x1

    .line 408
    goto :goto_f

    .line 409
    :cond_12
    const/4 v9, 0x0

    .line 410
    :goto_f
    move v12, v9

    .line 411
    goto :goto_10

    .line 412
    :cond_13
    move/from16 v12, v34

    .line 413
    .line 414
    :goto_10
    add-int/lit8 v9, v31, 0x1

    .line 415
    .line 416
    move/from16 v10, v33

    .line 417
    .line 418
    const/16 v16, 0x0

    .line 419
    .line 420
    const/16 v22, 0x1

    .line 421
    .line 422
    goto :goto_e

    .line 423
    :cond_14
    move/from16 v33, v10

    .line 424
    .line 425
    move/from16 v34, v12

    .line 426
    .line 427
    iget v9, v7, LB/u;->N:I

    .line 428
    .line 429
    if-nez v9, :cond_18

    .line 430
    .line 431
    iget-object v6, v8, LB/j;->q:LO/t;

    .line 432
    .line 433
    invoke-interface {v6}, LO/t;->k()I

    .line 434
    .line 435
    .line 436
    move-result v6

    .line 437
    aget-object v6, v26, v6

    .line 438
    .line 439
    iget-object v3, v3, LC/c;->m:Ljava/util/HashMap;

    .line 440
    .line 441
    invoke-virtual {v3, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    check-cast v3, LC/b;

    .line 446
    .line 447
    if-eqz v3, :cond_15

    .line 448
    .line 449
    const/4 v12, 0x0

    .line 450
    iput-boolean v12, v3, LC/b;->t:Z

    .line 451
    .line 452
    :cond_15
    move-object/from16 v3, v25

    .line 453
    .line 454
    iput-object v3, v8, LB/j;->n:LL/b;

    .line 455
    .line 456
    iput-object v3, v7, LB/u;->P:Lo/n;

    .line 457
    .line 458
    const/4 v10, 0x1

    .line 459
    iput-boolean v10, v7, LB/u;->a0:Z

    .line 460
    .line 461
    invoke-virtual/range {v28 .. v28}, Ljava/util/ArrayList;->clear()V

    .line 462
    .line 463
    .line 464
    invoke-virtual/range {v30 .. v30}, LP/p;->d()Z

    .line 465
    .line 466
    .line 467
    move-result v3

    .line 468
    if-eqz v3, :cond_17

    .line 469
    .line 470
    iget-boolean v3, v7, LB/u;->L:Z

    .line 471
    .line 472
    if-eqz v3, :cond_16

    .line 473
    .line 474
    iget-object v3, v7, LB/u;->E:[LB/t;

    .line 475
    .line 476
    array-length v6, v3

    .line 477
    const/4 v9, 0x0

    .line 478
    :goto_11
    if-ge v9, v6, :cond_16

    .line 479
    .line 480
    aget-object v11, v3, v9

    .line 481
    .line 482
    invoke-virtual {v11}, LL/b0;->g()V

    .line 483
    .line 484
    .line 485
    add-int/lit8 v9, v9, 0x1

    .line 486
    .line 487
    goto :goto_11

    .line 488
    :cond_16
    invoke-virtual/range {v30 .. v30}, LP/p;->b()V

    .line 489
    .line 490
    .line 491
    goto :goto_12

    .line 492
    :cond_17
    invoke-virtual {v7}, LB/u;->G()V

    .line 493
    .line 494
    .line 495
    :goto_12
    move-object v12, v8

    .line 496
    move/from16 v6, v17

    .line 497
    .line 498
    move/from16 v35, v23

    .line 499
    .line 500
    move/from16 v38, v24

    .line 501
    .line 502
    move-object/from16 v36, v27

    .line 503
    .line 504
    move/from16 v9, v34

    .line 505
    .line 506
    const/16 v29, -0x1

    .line 507
    .line 508
    move-object/from16 v17, v13

    .line 509
    .line 510
    move-object/from16 v23, v14

    .line 511
    .line 512
    move-object v13, v7

    .line 513
    goto/16 :goto_17

    .line 514
    .line 515
    :cond_18
    const/4 v10, 0x1

    .line 516
    invoke-virtual/range {v28 .. v28}, Ljava/util/ArrayList;->isEmpty()Z

    .line 517
    .line 518
    .line 519
    move-result v3

    .line 520
    if-nez v3, :cond_1c

    .line 521
    .line 522
    sget v3, Lr/w;->a:I

    .line 523
    .line 524
    invoke-static {v6, v11}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    move-result v3

    .line 528
    if-nez v3, :cond_1c

    .line 529
    .line 530
    iget-boolean v3, v7, LB/u;->b0:Z

    .line 531
    .line 532
    if-nez v3, :cond_1b

    .line 533
    .line 534
    const-wide/16 v11, 0x0

    .line 535
    .line 536
    cmp-long v3, v4, v11

    .line 537
    .line 538
    if-gez v3, :cond_19

    .line 539
    .line 540
    neg-long v11, v4

    .line 541
    :cond_19
    invoke-virtual {v7}, LB/u;->z()LB/l;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    move-wide/from16 v25, v11

    .line 546
    .line 547
    invoke-virtual {v8, v3, v4, v5}, LB/j;->a(LB/l;J)[LM/o;

    .line 548
    .line 549
    .line 550
    move-result-object v11

    .line 551
    move-object v12, v8

    .line 552
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    move/from16 v22, v10

    .line 558
    .line 559
    iget-object v10, v7, LB/u;->x:Ljava/util/List;

    .line 560
    .line 561
    move/from16 v37, v17

    .line 562
    .line 563
    move/from16 v35, v23

    .line 564
    .line 565
    move/from16 v38, v24

    .line 566
    .line 567
    move-object/from16 v36, v27

    .line 568
    .line 569
    const/16 v29, -0x1

    .line 570
    .line 571
    move-object/from16 v17, v13

    .line 572
    .line 573
    move-object/from16 v23, v14

    .line 574
    .line 575
    move-object v14, v3

    .line 576
    move-object v3, v6

    .line 577
    move-object v13, v7

    .line 578
    move-wide/from16 v6, v25

    .line 579
    .line 580
    invoke-interface/range {v3 .. v11}, LO/t;->h(JJJLjava/util/List;[LM/o;)V

    .line 581
    .line 582
    .line 583
    iget-object v6, v12, LB/j;->h:Lo/P;

    .line 584
    .line 585
    iget-object v7, v14, LM/f;->m:Lo/n;

    .line 586
    .line 587
    invoke-virtual {v6, v7}, Lo/P;->a(Lo/n;)I

    .line 588
    .line 589
    .line 590
    move-result v6

    .line 591
    invoke-interface {v3}, LO/t;->k()I

    .line 592
    .line 593
    .line 594
    move-result v3

    .line 595
    if-eq v3, v6, :cond_1a

    .line 596
    .line 597
    const/4 v10, 0x1

    .line 598
    goto :goto_13

    .line 599
    :cond_1a
    const/4 v10, 0x1

    .line 600
    goto :goto_14

    .line 601
    :cond_1b
    move-object v12, v8

    .line 602
    move/from16 v37, v17

    .line 603
    .line 604
    move/from16 v35, v23

    .line 605
    .line 606
    move/from16 v38, v24

    .line 607
    .line 608
    move-object/from16 v36, v27

    .line 609
    .line 610
    const/16 v29, -0x1

    .line 611
    .line 612
    move-object/from16 v17, v13

    .line 613
    .line 614
    move-object/from16 v23, v14

    .line 615
    .line 616
    move-object v13, v7

    .line 617
    :goto_13
    iput-boolean v10, v13, LB/u;->a0:Z

    .line 618
    .line 619
    move v3, v10

    .line 620
    move v9, v3

    .line 621
    goto :goto_15

    .line 622
    :cond_1c
    move-object v12, v8

    .line 623
    move/from16 v37, v17

    .line 624
    .line 625
    move/from16 v35, v23

    .line 626
    .line 627
    move/from16 v38, v24

    .line 628
    .line 629
    move-object/from16 v36, v27

    .line 630
    .line 631
    const/16 v29, -0x1

    .line 632
    .line 633
    move-object/from16 v17, v13

    .line 634
    .line 635
    move-object/from16 v23, v14

    .line 636
    .line 637
    move-object v13, v7

    .line 638
    :goto_14
    move/from16 v3, v19

    .line 639
    .line 640
    move/from16 v9, v34

    .line 641
    .line 642
    :goto_15
    if-eqz v9, :cond_1e

    .line 643
    .line 644
    invoke-virtual {v13, v4, v5, v3}, LB/u;->H(JZ)Z

    .line 645
    .line 646
    .line 647
    move/from16 v6, v37

    .line 648
    .line 649
    const/4 v3, 0x0

    .line 650
    :goto_16
    if-ge v3, v6, :cond_1f

    .line 651
    .line 652
    aget-object v7, v21, v3

    .line 653
    .line 654
    if-eqz v7, :cond_1d

    .line 655
    .line 656
    aput-boolean v10, p4, v3

    .line 657
    .line 658
    :cond_1d
    add-int/lit8 v3, v3, 0x1

    .line 659
    .line 660
    const/4 v10, 0x1

    .line 661
    goto :goto_16

    .line 662
    :cond_1e
    move/from16 v6, v37

    .line 663
    .line 664
    :cond_1f
    :goto_17
    iget-object v3, v13, LB/u;->B:Ljava/util/ArrayList;

    .line 665
    .line 666
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 667
    .line 668
    .line 669
    const/4 v7, 0x0

    .line 670
    :goto_18
    if-ge v7, v6, :cond_21

    .line 671
    .line 672
    aget-object v8, v21, v7

    .line 673
    .line 674
    if-eqz v8, :cond_20

    .line 675
    .line 676
    check-cast v8, LB/o;

    .line 677
    .line 678
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 679
    .line 680
    .line 681
    :cond_20
    add-int/lit8 v7, v7, 0x1

    .line 682
    .line 683
    goto :goto_18

    .line 684
    :cond_21
    const/4 v10, 0x1

    .line 685
    iput-boolean v10, v13, LB/u;->b0:Z

    .line 686
    .line 687
    const/4 v3, 0x0

    .line 688
    const/4 v7, 0x0

    .line 689
    :goto_19
    array-length v8, v1

    .line 690
    if-ge v3, v8, :cond_25

    .line 691
    .line 692
    aget-object v8, v21, v3

    .line 693
    .line 694
    aget v10, v17, v3

    .line 695
    .line 696
    move/from16 v11, v38

    .line 697
    .line 698
    if-ne v10, v11, :cond_22

    .line 699
    .line 700
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 701
    .line 702
    .line 703
    move-object/from16 v10, v36

    .line 704
    .line 705
    aput-object v8, v10, v3

    .line 706
    .line 707
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 708
    .line 709
    .line 710
    move-result-object v7

    .line 711
    invoke-virtual {v15, v8, v7}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 712
    .line 713
    .line 714
    const/4 v7, 0x1

    .line 715
    goto :goto_1b

    .line 716
    :cond_22
    move-object/from16 v10, v36

    .line 717
    .line 718
    aget v14, v20, v3

    .line 719
    .line 720
    if-ne v14, v11, :cond_24

    .line 721
    .line 722
    if-nez v8, :cond_23

    .line 723
    .line 724
    const/4 v8, 0x1

    .line 725
    goto :goto_1a

    .line 726
    :cond_23
    const/4 v8, 0x0

    .line 727
    :goto_1a
    invoke-static {v8}, Lr/k;->g(Z)V

    .line 728
    .line 729
    .line 730
    :cond_24
    :goto_1b
    add-int/lit8 v3, v3, 0x1

    .line 731
    .line 732
    move-object/from16 v36, v10

    .line 733
    .line 734
    move/from16 v38, v11

    .line 735
    .line 736
    goto :goto_19

    .line 737
    :cond_25
    move-object/from16 v10, v36

    .line 738
    .line 739
    move/from16 v11, v38

    .line 740
    .line 741
    move/from16 v3, v18

    .line 742
    .line 743
    if-eqz v7, :cond_29

    .line 744
    .line 745
    aput-object v13, v23, v3

    .line 746
    .line 747
    add-int/lit8 v18, v3, 0x1

    .line 748
    .line 749
    if-nez v3, :cond_27

    .line 750
    .line 751
    const/4 v3, 0x1

    .line 752
    iput-boolean v3, v12, LB/j;->l:Z

    .line 753
    .line 754
    if-nez v9, :cond_26

    .line 755
    .line 756
    iget-object v3, v0, LB/m;->D:[LB/u;

    .line 757
    .line 758
    array-length v7, v3

    .line 759
    if-eqz v7, :cond_26

    .line 760
    .line 761
    const/16 v16, 0x0

    .line 762
    .line 763
    aget-object v3, v3, v16

    .line 764
    .line 765
    if-eq v13, v3, :cond_29

    .line 766
    .line 767
    :cond_26
    iget-object v3, v0, LB/m;->t:LA/c;

    .line 768
    .line 769
    iget-object v3, v3, LA/c;->k:Ljava/lang/Object;

    .line 770
    .line 771
    check-cast v3, Landroid/util/SparseArray;

    .line 772
    .line 773
    invoke-virtual {v3}, Landroid/util/SparseArray;->clear()V

    .line 774
    .line 775
    .line 776
    const/16 v19, 0x1

    .line 777
    .line 778
    goto :goto_1d

    .line 779
    :cond_27
    iget v3, v0, LB/m;->E:I

    .line 780
    .line 781
    if-ge v11, v3, :cond_28

    .line 782
    .line 783
    const/4 v9, 0x1

    .line 784
    goto :goto_1c

    .line 785
    :cond_28
    const/4 v9, 0x0

    .line 786
    :goto_1c
    iput-boolean v9, v12, LB/j;->l:Z

    .line 787
    .line 788
    :cond_29
    :goto_1d
    add-int/lit8 v8, v11, 0x1

    .line 789
    .line 790
    move-object/from16 v13, v17

    .line 791
    .line 792
    move-object/from16 v12, v20

    .line 793
    .line 794
    move-object/from16 v9, v21

    .line 795
    .line 796
    move-object/from16 v14, v23

    .line 797
    .line 798
    move-object/from16 v11, v32

    .line 799
    .line 800
    move/from16 v3, v35

    .line 801
    .line 802
    const/16 v16, 0x0

    .line 803
    .line 804
    move/from16 v17, v6

    .line 805
    .line 806
    move-object v6, v10

    .line 807
    move/from16 v10, v33

    .line 808
    .line 809
    goto/16 :goto_4

    .line 810
    .line 811
    :cond_2a
    move v7, v3

    .line 812
    move-object v10, v6

    .line 813
    move-object/from16 v23, v14

    .line 814
    .line 815
    move/from16 v12, v16

    .line 816
    .line 817
    move/from16 v3, v18

    .line 818
    .line 819
    invoke-static {v10, v12, v2, v12, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 820
    .line 821
    .line 822
    move-object/from16 v1, v23

    .line 823
    .line 824
    invoke-static {v3, v1}, Lr/w;->L(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    move-result-object v1

    .line 828
    check-cast v1, [LB/u;

    .line 829
    .line 830
    iput-object v1, v0, LB/m;->D:[LB/u;

    .line 831
    .line 832
    invoke-static {v1}, LS0/I;->k([Ljava/lang/Object;)LS0/Z;

    .line 833
    .line 834
    .line 835
    move-result-object v1

    .line 836
    new-instance v2, LA0/a;

    .line 837
    .line 838
    const/4 v10, 0x1

    .line 839
    invoke-direct {v2, v10}, LA0/a;-><init>(I)V

    .line 840
    .line 841
    .line 842
    invoke-static {v1, v2}, LS0/r;->u(Ljava/util/List;LR0/d;)Ljava/util/AbstractList;

    .line 843
    .line 844
    .line 845
    move-result-object v2

    .line 846
    iget-object v3, v0, LB/m;->u:LB/k;

    .line 847
    .line 848
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 849
    .line 850
    .line 851
    new-instance v3, LL/m;

    .line 852
    .line 853
    invoke-direct {v3, v1, v2}, LL/m;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 854
    .line 855
    .line 856
    iput-object v3, v0, LB/m;->F:LL/m;

    .line 857
    .line 858
    return-wide v4
.end method

.method public final n()LL/k0;
    .locals 1

    .line 1
    iget-object v0, p0, LB/m;->B:LL/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final o(Lv/M;)Z
    .locals 7

    .line 1
    iget-object v0, p0, LB/m;->B:LL/k0;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object p1, p0, LB/m;->C:[LB/u;

    .line 6
    .line 7
    array-length v0, p1

    .line 8
    const/4 v1, 0x0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    if-ge v2, v0, :cond_1

    .line 11
    .line 12
    aget-object v3, p1, v2

    .line 13
    .line 14
    iget-boolean v4, v3, LB/u;->M:Z

    .line 15
    .line 16
    if-nez v4, :cond_0

    .line 17
    .line 18
    new-instance v4, Lv/L;

    .line 19
    .line 20
    invoke-direct {v4}, Lv/L;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-wide v5, v3, LB/u;->Y:J

    .line 24
    .line 25
    iput-wide v5, v4, Lv/L;->a:J

    .line 26
    .line 27
    new-instance v5, Lv/M;

    .line 28
    .line 29
    invoke-direct {v5, v4}, Lv/M;-><init>(Lv/L;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v5}, LB/u;->o(Lv/M;)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return v1

    .line 39
    :cond_2
    iget-object v0, p0, LB/m;->F:LL/m;

    .line 40
    .line 41
    invoke-virtual {v0, p1}, LL/m;->o(Lv/M;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    return p1
.end method

.method public final p()J
    .locals 2

    .line 1
    iget-object v0, p0, LB/m;->F:LL/m;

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
    .locals 5

    .line 1
    iget-object v0, p0, LB/m;->C:[LB/u;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_2

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    invoke-virtual {v3}, LB/u;->D()V

    .line 10
    .line 11
    .line 12
    iget-boolean v4, v3, LB/u;->c0:Z

    .line 13
    .line 14
    if-eqz v4, :cond_1

    .line 15
    .line 16
    iget-boolean v3, v3, LB/u;->M:Z

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const-string v0, "Loading finished before preparation is complete."

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-static {v1, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    throw v0

    .line 29
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    return-void
.end method

.method public final t(J)J
    .locals 4

    .line 1
    iget-object v0, p0, LB/m;->D:[LB/u;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    if-lez v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aget-object v0, v0, v1

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2, v1}, LB/u;->H(JZ)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    :goto_0
    iget-object v2, p0, LB/m;->D:[LB/u;

    .line 15
    .line 16
    array-length v3, v2

    .line 17
    if-ge v1, v3, :cond_0

    .line 18
    .line 19
    aget-object v2, v2, v1

    .line 20
    .line 21
    invoke-virtual {v2, p1, p2, v0}, LB/u;->H(JZ)Z

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, LB/m;->t:LA/c;

    .line 30
    .line 31
    iget-object v0, v0, LA/c;->k:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Landroid/util/SparseArray;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-wide p1
.end method

.method public final u(J)V
    .locals 9

    .line 1
    iget-object v0, p0, LB/m;->D:[LB/u;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_2

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    iget-boolean v5, v4, LB/u;->L:Z

    .line 11
    .line 12
    if-eqz v5, :cond_1

    .line 13
    .line 14
    invoke-virtual {v4}, LB/u;->B()Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    iget-object v5, v4, LB/u;->E:[LB/t;

    .line 22
    .line 23
    array-length v5, v5

    .line 24
    move v6, v2

    .line 25
    :goto_1
    if-ge v6, v5, :cond_1

    .line 26
    .line 27
    iget-object v7, v4, LB/u;->E:[LB/t;

    .line 28
    .line 29
    aget-object v7, v7, v6

    .line 30
    .line 31
    iget-object v8, v4, LB/u;->W:[Z

    .line 32
    .line 33
    aget-boolean v8, v8, v6

    .line 34
    .line 35
    invoke-virtual {v7, p1, p2, v8}, LL/b0;->f(JZ)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v6, v6, 0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-void
.end method

.method public final v(J)V
    .locals 1

    .line 1
    iget-object v0, p0, LB/m;->F:LL/m;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LL/m;->v(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
