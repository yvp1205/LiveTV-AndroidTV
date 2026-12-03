.class public final LE/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li1/b;


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LE/q;Landroid/media/MediaFormat;Lo/n;Landroid/view/Surface;Landroid/media/MediaCrypto;LC/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LE/l;->a:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, LE/l;->b:Ljava/lang/Object;

    .line 4
    iput-object p3, p0, LE/l;->c:Ljava/lang/Object;

    .line 5
    iput-object p4, p0, LE/l;->d:Ljava/lang/Object;

    .line 6
    iput-object p5, p0, LE/l;->e:Ljava/lang/Object;

    .line 7
    iput-object p6, p0, LE/l;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Landroidx/lifecycle/f;)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LE/l;->b:Ljava/lang/Object;

    .line 10
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LE/l;->c:Ljava/lang/Object;

    .line 11
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LE/l;->d:Ljava/lang/Object;

    .line 12
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LE/l;->e:Ljava/lang/Object;

    .line 13
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 14
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LE/l;->f:Ljava/lang/Object;

    .line 15
    iput-object p1, p0, LE/l;->a:Ljava/lang/Object;

    .line 16
    new-instance p1, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;

    invoke-direct {p1, p2}, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;-><init>(Landroidx/lifecycle/f;)V

    return-void
.end method

.method public constructor <init>(Lo/M;)V
    .locals 0

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, LE/l;->a:Ljava/lang/Object;

    .line 19
    sget-object p1, LS0/I;->k:LS0/G;

    .line 20
    sget-object p1, LS0/Z;->n:LS0/Z;

    .line 21
    iput-object p1, p0, LE/l;->b:Ljava/lang/Object;

    .line 22
    sget-object p1, LS0/e0;->p:LS0/e0;

    iput-object p1, p0, LE/l;->c:Ljava/lang/Object;

    return-void
.end method

.method public static b(Lo/J;LS0/I;LL/C;Lo/M;)LL/C;
    .locals 11

    .line 1
    check-cast p0, Lv/D;

    .line 2
    .line 3
    invoke-virtual {p0}, Lv/D;->l()Lo/O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lv/D;->D()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lv/D;->b0:Lv/b0;

    .line 11
    .line 12
    iget-object v1, v1, Lv/b0;->a:Lo/O;

    .line 13
    .line 14
    invoke-virtual {v1}, Lo/O;->p()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    move v1, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v1, p0, Lv/D;->b0:Lv/b0;

    .line 24
    .line 25
    iget-object v3, v1, Lv/b0;->a:Lo/O;

    .line 26
    .line 27
    iget-object v1, v1, Lv/b0;->b:LL/C;

    .line 28
    .line 29
    iget-object v1, v1, LL/C;->a:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {v3, v1}, Lo/O;->b(Ljava/lang/Object;)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    :goto_0
    invoke-virtual {v0}, Lo/O;->p()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/4 v4, 0x0

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    move-object v6, v4

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {v0, v1}, Lo/O;->l(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    move-object v6, v3

    .line 49
    :goto_1
    invoke-virtual {p0}, Lv/D;->q()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_3

    .line 54
    .line 55
    invoke-virtual {v0}, Lo/O;->p()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_2
    invoke-virtual {v0, v1, p3, v2}, Lo/O;->f(ILo/M;Z)Lo/M;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0}, Lv/D;->j()J

    .line 67
    .line 68
    .line 69
    move-result-wide v7

    .line 70
    invoke-static {v7, v8}, Lr/w;->J(J)J

    .line 71
    .line 72
    .line 73
    move-result-wide v7

    .line 74
    iget-wide v9, p3, Lo/M;->e:J

    .line 75
    .line 76
    sub-long/2addr v7, v9

    .line 77
    invoke-virtual {v0, v7, v8}, Lo/M;->b(J)I

    .line 78
    .line 79
    .line 80
    move-result p3

    .line 81
    :goto_2
    move v10, p3

    .line 82
    goto :goto_4

    .line 83
    :cond_3
    :goto_3
    const/4 p3, -0x1

    .line 84
    goto :goto_2

    .line 85
    :goto_4
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    if-ge v2, p3, :cond_5

    .line 90
    .line 91
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    move-object v5, p3

    .line 96
    check-cast v5, LL/C;

    .line 97
    .line 98
    invoke-virtual {p0}, Lv/D;->q()Z

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    invoke-virtual {p0}, Lv/D;->g()I

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    invoke-virtual {p0}, Lv/D;->h()I

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    invoke-static/range {v5 .. v10}, LE/l;->c(LL/C;Ljava/lang/Object;ZIII)Z

    .line 111
    .line 112
    .line 113
    move-result p3

    .line 114
    if-eqz p3, :cond_4

    .line 115
    .line 116
    return-object v5

    .line 117
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_5
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-eqz p1, :cond_6

    .line 125
    .line 126
    if-eqz p2, :cond_6

    .line 127
    .line 128
    invoke-virtual {p0}, Lv/D;->q()Z

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    invoke-virtual {p0}, Lv/D;->g()I

    .line 133
    .line 134
    .line 135
    move-result v8

    .line 136
    invoke-virtual {p0}, Lv/D;->h()I

    .line 137
    .line 138
    .line 139
    move-result v9

    .line 140
    move-object v5, p2

    .line 141
    invoke-static/range {v5 .. v10}, LE/l;->c(LL/C;Ljava/lang/Object;ZIII)Z

    .line 142
    .line 143
    .line 144
    move-result p0

    .line 145
    if-eqz p0, :cond_6

    .line 146
    .line 147
    return-object v5

    .line 148
    :cond_6
    return-object v4
.end method

.method public static c(LL/C;Ljava/lang/Object;ZIII)Z
    .locals 2

    .line 1
    iget-object v0, p0, LL/C;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, LL/C;->b:I

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    if-eqz p2, :cond_1

    .line 14
    .line 15
    if-ne v1, p3, :cond_1

    .line 16
    .line 17
    iget p1, p0, LL/C;->c:I

    .line 18
    .line 19
    if-eq p1, p4, :cond_2

    .line 20
    .line 21
    :cond_1
    if-nez p2, :cond_3

    .line 22
    .line 23
    const/4 p1, -0x1

    .line 24
    if-ne v1, p1, :cond_3

    .line 25
    .line 26
    iget p0, p0, LL/C;->e:I

    .line 27
    .line 28
    if-ne p0, p5, :cond_3

    .line 29
    .line 30
    :cond_2
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_3
    return v0
.end method


# virtual methods
.method public a(LH/p;LL/C;Lo/O;)V
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p2, LL/C;->a:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lo/O;->b(Ljava/lang/Object;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, -0x1

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, p2, p3}, LH/p;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    iget-object p3, p0, LE/l;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p3, LS0/e0;

    .line 20
    .line 21
    invoke-virtual {p3, p2}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    check-cast p3, Lo/O;

    .line 26
    .line 27
    if-eqz p3, :cond_2

    .line 28
    .line 29
    invoke-virtual {p1, p2, p3}, LH/p;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_2
    :goto_0
    return-void
.end method

.method public d(IILandroid/content/Intent;)Z
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    iget-object v1, p0, LE/l;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    :cond_0
    move v2, v1

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_3

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lo1/a;

    .line 27
    .line 28
    iget-object v3, v3, Lo1/a;->m:Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_1
    const/4 v2, -0x1

    .line 44
    if-ne p2, v2, :cond_2

    .line 45
    .line 46
    const-string v2, "android.intent.extra.PROCESS_TEXT"

    .line 47
    .line 48
    invoke-virtual {p3, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    const/4 v2, 0x0

    .line 54
    :goto_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Lk1/k;

    .line 63
    .line 64
    invoke-virtual {v3, v2}, Lk1/k;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :goto_2
    const/4 v2, 0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    return v2
.end method

.method public e(Lo/O;)V
    .locals 3

    .line 1
    new-instance v0, LH/p;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, LH/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LE/l;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, LS0/I;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, LE/l;->e:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, LL/C;

    .line 20
    .line 21
    invoke-virtual {p0, v0, v1, p1}, LE/l;->a(LH/p;LL/C;Lo/O;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, LE/l;->f:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, LL/C;

    .line 27
    .line 28
    iget-object v2, p0, LE/l;->e:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v2, LL/C;

    .line 31
    .line 32
    invoke-static {v1, v2}, La/a;->w(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    iget-object v1, p0, LE/l;->f:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, LL/C;

    .line 41
    .line 42
    invoke-virtual {p0, v0, v1, p1}, LE/l;->a(LH/p;LL/C;Lo/O;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object v1, p0, LE/l;->d:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, LL/C;

    .line 48
    .line 49
    iget-object v2, p0, LE/l;->e:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v2, LL/C;

    .line 52
    .line 53
    invoke-static {v1, v2}, La/a;->w(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_3

    .line 58
    .line 59
    iget-object v1, p0, LE/l;->d:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v1, LL/C;

    .line 62
    .line 63
    iget-object v2, p0, LE/l;->f:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v2, LL/C;

    .line 66
    .line 67
    invoke-static {v1, v2}, La/a;->w(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_3

    .line 72
    .line 73
    iget-object v1, p0, LE/l;->d:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, LL/C;

    .line 76
    .line 77
    invoke-virtual {p0, v0, v1, p1}, LE/l;->a(LH/p;LL/C;Lo/O;)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_1
    const/4 v1, 0x0

    .line 82
    :goto_0
    iget-object v2, p0, LE/l;->b:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v2, LS0/I;

    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->size()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-ge v1, v2, :cond_2

    .line 91
    .line 92
    iget-object v2, p0, LE/l;->b:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v2, LS0/I;

    .line 95
    .line 96
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    check-cast v2, LL/C;

    .line 101
    .line 102
    invoke-virtual {p0, v0, v2, p1}, LE/l;->a(LH/p;LL/C;Lo/O;)V

    .line 103
    .line 104
    .line 105
    add-int/lit8 v1, v1, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    iget-object v1, p0, LE/l;->b:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v1, LS0/I;

    .line 111
    .line 112
    iget-object v2, p0, LE/l;->d:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v2, LL/C;

    .line 115
    .line 116
    invoke-virtual {v1, v2}, LS0/I;->contains(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_3

    .line 121
    .line 122
    iget-object v1, p0, LE/l;->d:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v1, LL/C;

    .line 125
    .line 126
    invoke-virtual {p0, v0, v1, p1}, LE/l;->a(LH/p;LL/C;Lo/O;)V

    .line 127
    .line 128
    .line 129
    :cond_3
    :goto_1
    invoke-virtual {v0}, LH/p;->b()LS0/e0;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iput-object p1, p0, LE/l;->c:Ljava/lang/Object;

    .line 134
    .line 135
    return-void
.end method
