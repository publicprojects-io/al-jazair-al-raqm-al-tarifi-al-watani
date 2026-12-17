// The README's code examples, run as tests so that the README cannot drift from the code.
// Generated from the same snippets as the README.
using System.Linq;
using Xunit;

namespace PublicProjects.Tests;

public class AlJazairAlRaqmAlTarifiAlWataniReadmeTests
{
    /// <summary>README: 1. Validate what the user typed</summary>
    [Fact]
    public void Tutorial1()
    {
        var typed = "109001601234560012";
        if (AlJazairAlRaqmAlTarifiAlWatani.Validate(typed) is null)
        {
            // Accept the value.
        }
        Assert.True(AlJazairAlRaqmAlTarifiAlWatani.IsValid(typed));
    }

    /// <summary>README: 2. Tell the user what is wrong</summary>
    [Fact]
    public void Tutorial2()
    {
        static string Message(AlJazairAlRaqmAlTarifiAlWataniError error) => error switch
        {
                AlJazairAlRaqmAlTarifiAlWataniError.Characters => "This number contains characters that are not allowed.",
                AlJazairAlRaqmAlTarifiAlWataniError.Length => "This number has the wrong number of characters.",
                AlJazairAlRaqmAlTarifiAlWataniError.Checksum => "This number looks mistyped: its check digit does not match.",
                AlJazairAlRaqmAlTarifiAlWataniError.Date => "The date of birth in this number is not a real date.",
                AlJazairAlRaqmAlTarifiAlWataniError.Structure => "This number does not follow the issuing rules.",
            _ => "This number is not valid.",
        };

        var error = AlJazairAlRaqmAlTarifiAlWatani.Validate("\u00a709001601234560012");
        Assert.Equal("This number contains characters that are not allowed.", error is { } e ? Message(e) : "");
    }

    /// <summary>README: 3. Keep the validated value</summary>
    [Fact]
    public void Tutorial3()
    {
        static string Record(AlJazairAlRaqmAlTarifiAlWatani id) => $"stored {id.Value.Length} characters";

        var id = AlJazairAlRaqmAlTarifiAlWatani.Parse("109001601234560012");
        Assert.Equal("109001601234560012", id.Value);
        Assert.Equal("stored 18 characters", Record(id));
    }

    /// <summary>README: 4. Normalize before storing</summary>
    [Fact]
    public void Tutorial4()
    {
        Assert.Equal("109001601234560012", AlJazairAlRaqmAlTarifiAlWatani.Compact("109001601234560012"));
    }

    /// <summary>README: 5. Check many values at once</summary>
    [Fact]
    public void Tutorial5()
    {
        string[] inputs = ["109001601234560012", "\u00a709001601234560012", ""];
        var accepted = inputs.Where(AlJazairAlRaqmAlTarifiAlWatani.IsValid).ToArray();
        Assert.Equal(new[] { "109001601234560012" }, accepted);

        var problems = inputs.Select(AlJazairAlRaqmAlTarifiAlWatani.Validate).Where(error => error is not null).ToArray();
        Assert.Equal(2, problems.Length);
    }

    /// <summary>README: 6. Catch an invalid value</summary>
    [Fact]
    public void Tutorial6()
    {
        var thrown = Assert.Throws<AlJazairAlRaqmAlTarifiAlWataniException>(() => AlJazairAlRaqmAlTarifiAlWatani.Parse("\u00a709001601234560012"));
        Assert.Equal(AlJazairAlRaqmAlTarifiAlWataniError.Characters, thrown.Error);
        Assert.False(AlJazairAlRaqmAlTarifiAlWatani.TryParse("\u00a709001601234560012", out _));
    }
}
