.class public final synthetic LH/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LH/f;->j:I

    iput-object p1, p0, LH/f;->k:Ljava/lang/Object;

    iput-object p2, p0, LH/f;->l:Ljava/lang/Object;

    iput-object p3, p0, LH/f;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LH/f;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH/f;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lv/Q;

    .line 9
    .line 10
    iget-object v1, p0, LH/f;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, LS0/F;

    .line 13
    .line 14
    iget-object v2, p0, LH/f;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, LL/C;

    .line 17
    .line 18
    iget-object v0, v0, Lv/Q;->c:Lw/c;

    .line 19
    .line 20
    invoke-virtual {v1}, LS0/F;->f()LS0/Z;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v3, v0, Lw/c;->d:LE/l;

    .line 25
    .line 26
    iget-object v0, v0, Lw/c;->g:Lo/J;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {v1}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    iput-object v4, v3, LE/l;->b:Ljava/lang/Object;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-nez v4, :cond_0

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    invoke-virtual {v1, v4}, LS0/Z;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, LL/C;

    .line 52
    .line 53
    iput-object v1, v3, LE/l;->e:Ljava/lang/Object;

    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    iput-object v2, v3, LE/l;->f:Ljava/lang/Object;

    .line 59
    .line 60
    :cond_0
    iget-object v1, v3, LE/l;->d:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, LL/C;

    .line 63
    .line 64
    if-nez v1, :cond_1

    .line 65
    .line 66
    iget-object v1, v3, LE/l;->b:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v1, LS0/I;

    .line 69
    .line 70
    iget-object v2, v3, LE/l;->e:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v2, LL/C;

    .line 73
    .line 74
    iget-object v4, v3, LE/l;->a:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v4, Lo/M;

    .line 77
    .line 78
    invoke-static {v0, v1, v2, v4}, LE/l;->b(Lo/J;LS0/I;LL/C;Lo/M;)LL/C;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iput-object v1, v3, LE/l;->d:Ljava/lang/Object;

    .line 83
    .line 84
    :cond_1
    check-cast v0, Lv/D;

    .line 85
    .line 86
    invoke-virtual {v0}, Lv/D;->l()Lo/O;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v3, v0}, LE/l;->e(Lo/O;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :pswitch_0
    iget-object v0, p0, LH/f;->k:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v0, LH/g;

    .line 97
    .line 98
    iget-object v1, p0, LH/f;->l:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v1, Ljava/lang/String;

    .line 101
    .line 102
    iget-object v2, p0, LH/f;->m:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v2, LH/e;

    .line 105
    .line 106
    iget-object v0, v0, LH/g;->l:LE/w;

    .line 107
    .line 108
    iget-object v0, v0, LE/w;->k:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v0, LH/t;

    .line 111
    .line 112
    iget-object v3, v0, LH/t;->d:LH/v;

    .line 113
    .line 114
    iput-object v1, v0, LH/t;->c:Ljava/lang/String;

    .line 115
    .line 116
    invoke-interface {v2}, LH/e;->A()LH/M;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    if-eqz v0, :cond_2

    .line 121
    .line 122
    iget-object v1, v3, LH/v;->m:LH/q;

    .line 123
    .line 124
    invoke-interface {v2}, LH/e;->h()I

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    iget-object v1, v1, LH/q;->r:LH/C;

    .line 129
    .line 130
    iget-object v1, v1, LH/C;->l:Ljava/util/Map;

    .line 131
    .line 132
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    const/4 v0, 0x1

    .line 140
    iput-boolean v0, v3, LH/v;->E:Z

    .line 141
    .line 142
    :cond_2
    invoke-virtual {v3}, LH/v;->k()V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    nop

    .line 147
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
