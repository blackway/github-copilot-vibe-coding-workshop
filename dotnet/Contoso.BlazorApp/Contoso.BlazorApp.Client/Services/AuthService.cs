using Blazored.LocalStorage;
using Contoso.BlazorApp.Client.Models;

namespace Contoso.BlazorApp.Client.Services;

public class AuthService
{
    private readonly ILocalStorageService _localStorage;
    private User? _currentUser;

    public event Action? OnAuthStateChanged;

    public AuthService(ILocalStorageService localStorage)
    {
        _localStorage = localStorage;
    }

    public User? CurrentUser => _currentUser;
    public bool IsAuthenticated => _currentUser != null;
    public bool IsLoading { get; private set; }

    public async Task InitializeAsync()
    {
        IsLoading = true;
        try
        {
            var userJson = await _localStorage.GetItemAsStringAsync("user");
            if (!string.IsNullOrEmpty(userJson))
            {
                _currentUser = System.Text.Json.JsonSerializer.Deserialize<User>(userJson);
            }
        }
        catch (Exception ex)
        {
            Console.Error.WriteLine($"Error loading user from storage: {ex.Message}");
            await _localStorage.RemoveItemAsync("user");
        }
        finally
        {
            IsLoading = false;
        }
    }

    public async Task<User> LoginAsync(string username)
    {
        IsLoading = true;
        try
        {
            var user = new User { Username = username.Trim() };
            _currentUser = user;
            var userJson = System.Text.Json.JsonSerializer.Serialize(user);
            await _localStorage.SetItemAsStringAsync("user", userJson);
            OnAuthStateChanged?.Invoke();
            return user;
        }
        finally
        {
            IsLoading = false;
        }
    }

    public async Task LogoutAsync()
    {
        _currentUser = null;
        await _localStorage.RemoveItemAsync("user");
        OnAuthStateChanged?.Invoke();
    }
}
