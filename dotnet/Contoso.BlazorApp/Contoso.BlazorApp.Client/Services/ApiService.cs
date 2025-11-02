using System.Net.Http.Headers;
using System.Net.Http.Json;
using System.Text;
using System.Web;
using Contoso.BlazorApp.Client.Models;

namespace Contoso.BlazorApp.Client.Services;

public class ApiService
{
    private readonly HttpClient _httpClient;
    private readonly AuthService _authService;

    public ApiService(HttpClient httpClient, AuthService authService)
    {
        _httpClient = httpClient;
        _authService = authService;
    }

    private void AddAuthHeaders()
    {
        var user = _authService.CurrentUser;
        if (user != null)
        {
            if (!string.IsNullOrEmpty(user.UserId))
            {
                _httpClient.DefaultRequestHeaders.Remove("X-User-ID");
                _httpClient.DefaultRequestHeaders.Add("X-User-ID", user.UserId);
            }
            if (!string.IsNullOrEmpty(user.Username))
            {
                _httpClient.DefaultRequestHeaders.Remove("x-username");
                _httpClient.DefaultRequestHeaders.Add("x-username", HttpUtility.UrlEncode(user.Username));
            }
        }
    }

    public async Task<List<Post>> GetPostsAsync()
    {
        AddAuthHeaders();
        var response = await _httpClient.GetFromJsonAsync<List<Post>>("api/posts");
        return response ?? new List<Post>();
    }

    public async Task<Post?> GetPostAsync(string postId)
    {
        AddAuthHeaders();
        return await _httpClient.GetFromJsonAsync<Post>($"api/posts/{postId}");
    }

    public async Task<Post?> CreatePostAsync(string content, string username)
    {
        AddAuthHeaders();
        var request = new CreatePostRequest { Username = username, Content = content };
        var response = await _httpClient.PostAsJsonAsync("api/posts", request);
        response.EnsureSuccessStatusCode();
        return await response.Content.ReadFromJsonAsync<Post>();
    }

    public async Task<Post?> UpdatePostAsync(string postId, string content, string username)
    {
        AddAuthHeaders();
        var request = new UpdatePostRequest { Username = username, Content = content };
        var response = await _httpClient.PatchAsJsonAsync($"api/posts/{postId}", request);
        response.EnsureSuccessStatusCode();
        return await response.Content.ReadFromJsonAsync<Post>();
    }

    public async Task DeletePostAsync(string postId)
    {
        AddAuthHeaders();
        var response = await _httpClient.DeleteAsync($"api/posts/{postId}");
        response.EnsureSuccessStatusCode();
    }

    public async Task<LikeResponse?> LikePostAsync(string postId, string username)
    {
        AddAuthHeaders();
        var request = new LikeRequest { Username = username };
        var response = await _httpClient.PostAsJsonAsync($"api/posts/{postId}/likes", request);
        response.EnsureSuccessStatusCode();
        return await response.Content.ReadFromJsonAsync<LikeResponse>();
    }

    public async Task<LikeResponse?> UnlikePostAsync(string postId)
    {
        AddAuthHeaders();
        var response = await _httpClient.DeleteAsync($"api/posts/{postId}/likes");
        response.EnsureSuccessStatusCode();
        return await response.Content.ReadFromJsonAsync<LikeResponse>();
    }

    public async Task<List<Comment>> GetCommentsAsync(string postId)
    {
        AddAuthHeaders();
        var response = await _httpClient.GetFromJsonAsync<List<Comment>>($"api/posts/{postId}/comments");
        return response ?? new List<Comment>();
    }

    public async Task<Comment?> CreateCommentAsync(string postId, string content, string username)
    {
        AddAuthHeaders();
        var request = new CreateCommentRequest { Username = username, Content = content };
        var response = await _httpClient.PostAsJsonAsync($"api/posts/{postId}/comments", request);
        response.EnsureSuccessStatusCode();
        return await response.Content.ReadFromJsonAsync<Comment>();
    }

    public async Task<Comment?> GetCommentAsync(string postId, string commentId)
    {
        AddAuthHeaders();
        return await _httpClient.GetFromJsonAsync<Comment>($"api/posts/{postId}/comments/{commentId}");
    }

    public async Task<Comment?> UpdateCommentAsync(string postId, string commentId, string content, string username)
    {
        AddAuthHeaders();
        var request = new UpdateCommentRequest { Username = username, Content = content };
        var response = await _httpClient.PatchAsJsonAsync($"api/posts/{postId}/comments/{commentId}", request);
        response.EnsureSuccessStatusCode();
        return await response.Content.ReadFromJsonAsync<Comment>();
    }

    public async Task DeleteCommentAsync(string postId, string commentId)
    {
        AddAuthHeaders();
        var response = await _httpClient.DeleteAsync($"api/posts/{postId}/comments/{commentId}");
        response.EnsureSuccessStatusCode();
    }
}
