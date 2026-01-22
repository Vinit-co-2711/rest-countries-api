import React, { useEffect, useState } from "react";
import axios from "axios";
import "./App.css";

const App = () => {
  const [countries, setCountries] = useState([]);
  const [searchName, setSearchName] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  useEffect(() => {
    fetchCountries();
  }, []);

  const fetchCountries = async (name = "") => {
    setLoading(true);
    setError("");

    try {
      const url = name
        ? `http://localhost:8080/api/countries?name=${name}`
        : `http://localhost:8080/api/countries`;

      const response = await axios.get(url);

      if (response.data && Array.isArray(response.data.countries)) {
        setCountries(response.data.countries);
      } else {
        setCountries([]);
      }
    } catch (err) {
      console.error(err);
      setError("Failed to fetch countries");
      setCountries([]);
    } finally {
      setLoading(false);
    }
  };

  // Handle search button
  const handleSearch = () => {
    fetchCountries(searchName.trim());
  };

  // Handle Enter key
  const handleKeyDown = (e) => {
    if (e.key === "Enter") {
      handleSearch();
    }
  };

  return (
    <div className="container">
      <h1>Countries Explorer</h1>

      <div className="search-bar">
        <input
          type="text"
          placeholder="Search by country name (e.g. India)"
          value={searchName}
          onChange={(e) => setSearchName(e.target.value)}
          onKeyDown={handleKeyDown}
        />
        <button onClick={handleSearch}>Search</button>
      </div>

      {/* STATUS */}
      {loading && <h2>Loading countries...</h2>}
      {error && <h2 style={{ color: "red" }}>{error}</h2>}

      {!loading && countries.length === 0 && (
        <p>No countries found</p>
      )}

      {/* TABLE */}
      {!loading && countries.length > 0 && (
        <table>
          <thead>
            <tr>
              <th>Country Code</th>
              <th>Country Name</th>
              <th>Continent</th>
            </tr>
          </thead>
          <tbody>
            {countries.map((country, index) => (
              <tr key={index}>
                <td>{country.code}</td>
                <td>{country.name}</td>
                <td>{country.continent}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
};

export default App;
