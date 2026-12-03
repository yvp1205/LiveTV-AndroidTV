.class public final Lr1/c;
.super Lq1/a;
.source "SourceFile"


# virtual methods
.method public final g()V
    .locals 9

    .line 1
    iget-object v0, p0, Lq1/a;->c:Lv/p;

    .line 2
    .line 3
    check-cast v0, Lv/D;

    .line 4
    .line 5
    invoke-virtual {v0}, Lv/D;->D()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lv/D;->L:Lo/n;

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    iget v2, v1, Lo/n;->x:I

    .line 14
    .line 15
    invoke-static {v2}, LB/z;->a(I)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget v3, v1, Lo/n;->u:I

    .line 20
    .line 21
    iget v1, v1, Lo/n;->v:I

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    if-eq v2, v4, :cond_1

    .line 25
    .line 26
    const/4 v4, 0x4

    .line 27
    if-ne v2, v4, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v5, v1

    .line 31
    move v4, v3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    const/4 v2, 0x0

    .line 34
    invoke-static {v2}, LB/z;->a(I)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    move v4, v1

    .line 39
    move v5, v3

    .line 40
    :goto_1
    invoke-virtual {v0}, Lv/D;->n()J

    .line 41
    .line 42
    .line 43
    move-result-wide v6

    .line 44
    invoke-static {v2}, LB/z;->e(I)I

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    iget-object v3, p0, Lq1/a;->d:Lq1/p;

    .line 49
    .line 50
    invoke-virtual/range {v3 .. v8}, Lq1/p;->a(IIJI)V

    .line 51
    .line 52
    .line 53
    return-void
.end method
