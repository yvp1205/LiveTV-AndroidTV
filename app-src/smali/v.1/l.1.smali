.class public final Lv/l;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LA/c;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv/l;->a:Landroid/content/Context;

    .line 5
    .line 6
    new-instance v0, LA/c;

    .line 7
    .line 8
    const/16 v1, 0x8

    .line 9
    .line 10
    invoke-direct {v0, p1, v1}, LA/c;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lv/l;->b:LA/c;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Landroid/os/Handler;Lv/A;Lv/A;Lv/A;Lv/A;)[Lv/f;
    .locals 11

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LR/g;

    .line 7
    .line 8
    iget-object v2, p0, Lv/l;->a:Landroid/content/Context;

    .line 9
    .line 10
    iget-object v5, p0, Lv/l;->b:LA/c;

    .line 11
    .line 12
    invoke-direct {v1, v2, v5, p1, p2}, LR/g;-><init>(Landroid/content/Context;LE/m;Landroid/os/Handler;Lv/A;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    new-instance p2, LR/j;

    .line 19
    .line 20
    invoke-direct {p2, v2}, LR/j;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    iget-boolean v1, p2, LR/j;->b:Z

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    xor-int/2addr v1, v3

    .line 27
    invoke-static {v1}, Lr/k;->g(Z)V

    .line 28
    .line 29
    .line 30
    iput-boolean v3, p2, LR/j;->b:Z

    .line 31
    .line 32
    iget-object v1, p2, LR/j;->d:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, LC/p;

    .line 35
    .line 36
    const/4 v9, 0x0

    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    new-instance v1, LC/p;

    .line 40
    .line 41
    new-array v3, v9, [Lp/d;

    .line 42
    .line 43
    new-instance v4, Lx/A;

    .line 44
    .line 45
    invoke-direct {v4}, Lx/A;-><init>()V

    .line 46
    .line 47
    .line 48
    new-instance v6, Lp/g;

    .line 49
    .line 50
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 51
    .line 52
    .line 53
    const/high16 v7, 0x3f800000    # 1.0f

    .line 54
    .line 55
    iput v7, v6, Lp/g;->c:F

    .line 56
    .line 57
    iput v7, v6, Lp/g;->d:F

    .line 58
    .line 59
    sget-object v7, Lp/b;->e:Lp/b;

    .line 60
    .line 61
    iput-object v7, v6, Lp/g;->e:Lp/b;

    .line 62
    .line 63
    iput-object v7, v6, Lp/g;->f:Lp/b;

    .line 64
    .line 65
    iput-object v7, v6, Lp/g;->g:Lp/b;

    .line 66
    .line 67
    iput-object v7, v6, Lp/g;->h:Lp/b;

    .line 68
    .line 69
    sget-object v7, Lp/d;->a:Ljava/nio/ByteBuffer;

    .line 70
    .line 71
    iput-object v7, v6, Lp/g;->k:Ljava/nio/ByteBuffer;

    .line 72
    .line 73
    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->asShortBuffer()Ljava/nio/ShortBuffer;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    iput-object v8, v6, Lp/g;->l:Ljava/nio/ShortBuffer;

    .line 78
    .line 79
    iput-object v7, v6, Lp/g;->m:Ljava/nio/ByteBuffer;

    .line 80
    .line 81
    const/4 v7, -0x1

    .line 82
    iput v7, v6, Lp/g;->b:I

    .line 83
    .line 84
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 85
    .line 86
    .line 87
    array-length v7, v3

    .line 88
    add-int/lit8 v7, v7, 0x2

    .line 89
    .line 90
    new-array v7, v7, [Lp/d;

    .line 91
    .line 92
    iput-object v7, v1, LC/p;->j:Ljava/lang/Object;

    .line 93
    .line 94
    const/4 v8, 0x0

    .line 95
    array-length v10, v3

    .line 96
    invoke-static {v3, v8, v7, v8, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 97
    .line 98
    .line 99
    iput-object v4, v1, LC/p;->k:Ljava/lang/Object;

    .line 100
    .line 101
    iput-object v6, v1, LC/p;->l:Ljava/lang/Object;

    .line 102
    .line 103
    array-length v8, v3

    .line 104
    aput-object v4, v7, v8

    .line 105
    .line 106
    array-length v3, v3

    .line 107
    add-int/lit8 v3, v3, 0x1

    .line 108
    .line 109
    aput-object v6, v7, v3

    .line 110
    .line 111
    iput-object v1, p2, LR/j;->d:Ljava/lang/Object;

    .line 112
    .line 113
    :cond_0
    iget-object v1, p2, LR/j;->g:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v1, Ll1/n;

    .line 116
    .line 117
    if-nez v1, :cond_1

    .line 118
    .line 119
    new-instance v1, Ll1/n;

    .line 120
    .line 121
    const/16 v3, 0x8

    .line 122
    .line 123
    invoke-direct {v1, v2, v3}, Ll1/n;-><init>(Landroid/content/Context;I)V

    .line 124
    .line 125
    .line 126
    iput-object v1, p2, LR/j;->g:Ljava/lang/Object;

    .line 127
    .line 128
    :cond_1
    new-instance v8, Lx/v;

    .line 129
    .line 130
    invoke-direct {v8, p2}, Lx/v;-><init>(LR/j;)V

    .line 131
    .line 132
    .line 133
    new-instance v3, Lx/y;

    .line 134
    .line 135
    iget-object v4, p0, Lv/l;->a:Landroid/content/Context;

    .line 136
    .line 137
    move-object v6, p1

    .line 138
    move-object v7, p3

    .line 139
    invoke-direct/range {v3 .. v8}, Lx/y;-><init>(Landroid/content/Context;LE/m;Landroid/os/Handler;Lv/A;Lx/v;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    new-instance v1, LN/d;

    .line 150
    .line 151
    invoke-direct {v1, p4, p2}, LN/d;-><init>(Lv/A;Landroid/os/Looper;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    new-instance p2, LF/b;

    .line 162
    .line 163
    move-object/from16 v1, p5

    .line 164
    .line 165
    invoke-direct {p2, v1, p1}, LF/b;-><init>(Lv/A;Landroid/os/Looper;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    new-instance p1, LS/a;

    .line 172
    .line 173
    invoke-direct {p1}, LS/a;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    new-instance p1, LD/h;

    .line 180
    .line 181
    sget-object p2, LD/c;->a:LA/c;

    .line 182
    .line 183
    invoke-direct {p1, p2}, LD/h;-><init>(LD/c;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    new-array p1, v9, [Lv/f;

    .line 190
    .line 191
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    check-cast p1, [Lv/f;

    .line 196
    .line 197
    return-object p1
.end method
